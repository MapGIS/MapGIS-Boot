package com.zondy.mapgis.common.mybatis.handler;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ExceptionUtils;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.plugins.inner.TenantLineInnerInterceptor;
import com.zondy.mapgis.common.core.constant.UserConstants;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.mybatis.config.properties.TenantProperties;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.Parenthesis;
import net.sf.jsqlparser.expression.RowConstructor;
import net.sf.jsqlparser.expression.StringValue;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.expression.operators.relational.*;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.schema.Table;
import net.sf.jsqlparser.statement.insert.Insert;
import net.sf.jsqlparser.statement.select.PlainSelect;
import net.sf.jsqlparser.statement.select.Select;
import net.sf.jsqlparser.util.cnfexpression.MultiOrExpression;

import java.util.ArrayList;
import java.util.List;

/**
 * 租户拦截器
 *
 * @author xiongbo
 * @since 2024/7/12 15:36
 */
public class AppTenantLineInnerInterceptor extends TenantLineInnerInterceptor {
    private AppTenantLineHandler appTenantLineHandler;

    public AppTenantLineInnerInterceptor(TenantLineHandler tenantLineHandler) {
        super(tenantLineHandler);
        appTenantLineHandler = (AppTenantLineHandler) tenantLineHandler;
    }

    @Override
    protected void processInsert(Insert insert, int index, String sql, Object obj) {
        if (appTenantLineHandler.ignoreTable(insert.getTable().getName())) {
            // 过滤退出执行
            return;
        }
        List<Column> columns = insert.getColumns();
        if (CollectionUtils.isEmpty(columns)) {
            // 针对不给列名的insert 不处理
            return;
        }
        String tenantIdColumn = appTenantLineHandler.getTenantIdColumn();
        if (appTenantLineHandler.ignoreInsert(columns, tenantIdColumn)) {
            // 针对已给出租户列的insert 不处理
            return;
        }
        columns.add(new Column(tenantIdColumn));

        Long tanantIdLongValue = appTenantLineHandler.getTenantIdLongValue();
        TenantProperties.SharedTable sharedTable = null;

        if (appTenantLineHandler.sharedTable(insert.getTable().getName())) {
            sharedTable = appTenantLineHandler.getSharedTable(insert.getTable().getName());
            columns.add(new Column(appTenantLineHandler.getSharedTypeColumn()));

            if (tanantIdLongValue.longValue() != UserConstants.DEFAULT_TENANT_ID && sharedTable.getForSys()) {
                columns.add(new Column(appTenantLineHandler.getSharedTenantIdsColumn()));
            }
        }

        // fixed gitee pulls/141 duplicate update
        List<Expression> duplicateUpdateColumns = insert.getDuplicateUpdateExpressionList();
        if (CollectionUtils.isNotEmpty(duplicateUpdateColumns)) {
            EqualsTo equalsTo = new EqualsTo();
            equalsTo.setLeftExpression(new StringValue(tenantIdColumn));
            equalsTo.setRightExpression(appTenantLineHandler.getTenantId());
            duplicateUpdateColumns.add(equalsTo);
        }

        Select select = insert.getSelect();
        if (select != null && (select.getSelectBody() instanceof PlainSelect)) { //fix github issue 4998  修复升级到4.5版本的问题
            this.processInsertSelect(select.getSelectBody(), (String) obj);
        } else if (insert.getItemsList() != null) {
            // fixed github pull/295
            ItemsList itemsList = insert.getItemsList();
            Expression tenantId = appTenantLineHandler.getTenantId();
            if (itemsList instanceof MultiExpressionList) {
                ((MultiExpressionList) itemsList).getExpressionLists().forEach(el -> el.getExpressions().add(tenantId));
            } else {
                List<Expression> expressions = ((ExpressionList) itemsList).getExpressions();
                if (CollectionUtils.isNotEmpty(expressions)) {//fix github issue 4998 jsqlparse 4.5 批量insert ItemsList不是MultiExpressionList 了，需要特殊处理
                    int len = expressions.size();
                    for (int i = 0; i < len; i++) {
                        Expression expression = expressions.get(i);
                        if (expression instanceof RowConstructor) {
                            ((RowConstructor) expression).getExprList().getExpressions().add(tenantId);
                        } else if (expression instanceof Parenthesis) {
                            RowConstructor rowConstructor = new RowConstructor()
                                    .withExprList(new ExpressionList(((Parenthesis) expression).getExpression(), tenantId));
                            expressions.set(i, rowConstructor);
                        } else {
                            if (len - 1 == i) { // (?,?) 只有最后一个expre的时候才拼接tenantId
                                expressions.add(tenantId);
                                addSharedTenantExpressions(tanantIdLongValue, sharedTable, expressions);
                            }
                        }
                    }
                } else {
                    expressions.add(tenantId);
                    addSharedTenantExpressions(tanantIdLongValue, sharedTable, expressions);
                }
            }
        } else {
            throw ExceptionUtils.mpe("Failed to process multiple-table update, please exclude the tableName or statementId");
        }
    }

    /**
     * 支持跨租户共享查询时表达式构建
     *
     * @param currentExpression
     * @param table
     * @return
     */
    @Override
    public Expression buildTableExpression(final Table table, final Expression currentExpression, final String whereSegment) {
        if (appTenantLineHandler.ignoreTable(table.getName())) {
            return null;
        }

        Expression tenantIdExpression = getTenantLineHandler().getTenantId();
        Long tenantId = appTenantLineHandler.getTenantIdLongValue();

        // 第一部分
        // tenantId = 当前租户id
        EqualsTo tenantIdEqualsTo = new EqualsTo(getAliasColumn(table), tenantIdExpression);

        // 查看是否存在跨租户共享情况，如果不存在，直接返回租户Id=当前，如果存在，还要or另外两部分
        if (!appTenantLineHandler.sharedTable(table.getName())) {
            return tenantIdEqualsTo;
        }

        // 第二部分
        // shared_type = 2
        EqualsTo tenantTypeEqualsToPublic = new EqualsTo(new Column(appTenantLineHandler.getSharedTypeColumn()), new StringValue("2"));

        // 第三部分
        // shared_type = 1 and tenantId in shared_tenantIds
        String[] tenantIdLikes = {"{},%", "%,{},%", "%,{}"};
        List<Expression> sharedTenantIdsLikeExpressionlist = new ArrayList<>();

        for (String tenantIdLike : tenantIdLikes) {
            sharedTenantIdsLikeExpressionlist.add(new LikeExpression().withLeftExpression(new Column(appTenantLineHandler.getSharedTenantIdsColumn()))
                    .withRightExpression(new StringValue(StringUtils.format(tenantIdLike, tenantId))));
        }

        // 还要加上shared_tenantIds正好是只有当前租户ID的情况
        sharedTenantIdsLikeExpressionlist.add(new EqualsTo(new Column(appTenantLineHandler.getSharedTenantIdsColumn()), new StringValue(StringUtils.format("{}", tenantId))));

        // tenantId in shared_tenantIds
        MultiOrExpression sharedTenantIdsLikeOrExpression = new MultiOrExpression(sharedTenantIdsLikeExpressionlist);

        // shared_type = 1
        EqualsTo tenantTypeEqualsToAppoint = new EqualsTo(new Column(appTenantLineHandler.getSharedTypeColumn()), new StringValue("1"));

        AndExpression sharedTenantIdsExpression = new AndExpression();

        sharedTenantIdsExpression.withLeftExpression(tenantTypeEqualsToAppoint).withRightExpression(sharedTenantIdsLikeOrExpression);

        // 将3个部分or一起
        List<Expression> sharedTenantIdsExpressionlist = new ArrayList<>();

        sharedTenantIdsExpressionlist.add(tenantIdEqualsTo);
        sharedTenantIdsExpressionlist.add(tenantTypeEqualsToPublic);
        sharedTenantIdsExpressionlist.add(sharedTenantIdsExpression);

        MultiOrExpression sharedTenantIdsOrExpression = new MultiOrExpression(sharedTenantIdsExpressionlist);

        return sharedTenantIdsOrExpression;
    }

    /**
     * 添加租户共享表达式
     *
     * @param tanantId    租户ID
     * @param sharedTable 租户共享表
     * @param expressions 表达式列表
     */
    private void addSharedTenantExpressions(Long tanantId, TenantProperties.SharedTable sharedTable, List<Expression> expressions) {
        if (sharedTable == null) {
            return;
        }

        if (tanantId.longValue() == UserConstants.DEFAULT_TENANT_ID) {
            // 如果当前租户ID为1，就是系统租户时，需要检查当前查询的表是否配置了系统租户资源允许该租户访问的权限，
            // 如果sysForAll为true，那么需要将shared_type设置为'2'，
            // 否则，将shared_type设置为'0'【默认值】
            expressions.add(new StringValue(sharedTable.getSysForAll() ? "2" : "0"));
        } else {
            // 如果当前租户ID不为1，就是用户租户时，需要检查当前查询的表是否配置了针对系统租户可访问的权限，
            // 如果forSys为true，那么需要将shared_type设置为'1'，同时将shared_tenantIds设置为'1'，
            // 否则，将shared_type设置'0'【默认值】
            if (sharedTable.getForSys()) {
                expressions.add(new StringValue("1"));
                expressions.add(new StringValue("1"));
            } else {
                expressions.add(new StringValue("0"));
            }
        }
    }
}