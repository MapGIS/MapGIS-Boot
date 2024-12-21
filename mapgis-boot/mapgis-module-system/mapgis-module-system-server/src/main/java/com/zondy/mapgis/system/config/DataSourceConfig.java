package com.zondy.mapgis.system.config;

import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.creator.druid.DruidConfig;
import com.baomidou.dynamic.datasource.creator.druid.DruidDataSourceCreator;
import com.baomidou.dynamic.datasource.provider.DynamicDataSourceProvider;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import com.zondy.mapgis.common.core.utils.EnvUtils;
import com.zondy.mapgis.common.mybatis.config.properties.DataSourceProperties;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.sqlite.SQLiteConfig;

import javax.sql.DataSource;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * 数据源配置
 *
 * @author xiongbo
 * @since 2022/5/9 20:31
 */
@Slf4j
@Configuration
public class DataSourceConfig {
    @Autowired
    private DruidDataSourceCreator druidDataSourceCreator;

    @Primary
    @Bean
    public DataSource dataSource(DynamicDataSourceProperties properties, DataSourceProperties dsProp,
                                 List<DynamicDataSourceProvider> providers) {
        DynamicRoutingDataSource dynamicRoutingDataSource = new DynamicRoutingDataSource(providers);

        dynamicRoutingDataSource.setPrimary(properties.getPrimary());
        dynamicRoutingDataSource.setStrict(properties.getStrict());
        dynamicRoutingDataSource.setStrategy(properties.getStrategy());
        dynamicRoutingDataSource.setP6spy(properties.getP6spy());
        dynamicRoutingDataSource.setSeata(properties.getSeata());

        // master
        DataSource masterDataSource = createDataSource(dsProp, dsProp.getName());
        migrateDataBase(masterDataSource, dsProp.getName(), dsProp.getType());
        dynamicRoutingDataSource.addDataSource("master", masterDataSource);

        // access_log
        String accessLogDbName = dsProp.getName() + "-access-log";
        String accessLogSqlPath = dsProp.getType() + "-access-log";
        DataSource accessLogDataSource = createDataSource(dsProp, accessLogDbName);
        migrateDataBase(accessLogDataSource, accessLogDbName, accessLogSqlPath);
        dynamicRoutingDataSource.addDataSource("access_log", accessLogDataSource);

        // hardware-monitor
        String hardwareMonitorDbName = dsProp.getName() + "-hardware-monitor";
        String hardwareMonitorSqlPath = dsProp.getType() + "-hardware-monitor";
        DataSource hardwareMonitorDataSource = createDataSource(dsProp, hardwareMonitorDbName);
        migrateDataBase(hardwareMonitorDataSource, hardwareMonitorDbName, hardwareMonitorSqlPath);
        dynamicRoutingDataSource.addDataSource("hardware_monitor", hardwareMonitorDataSource);

        return dynamicRoutingDataSource;
    }

    DataSource createDataSource(DataSourceProperties dsProp, String dbName) {
        if ("mysql".equals(dsProp.getType())) {
            return createMySQLDataSource(dsProp, dbName);
        } else {
            return createPostgreSQLDataSource(dsProp, dbName);
        }
    }

    DataSource createMySQLDataSource(DataSourceProperties dsProp, String dbName) {
        DataSourceProperty dataSourceProperty = new DataSourceProperty();
        String dbUrl = "jdbc:mysql://" + dsProp.getHost() + ":" + dsProp.getPort() + "/" + dbName + "?useUnicode=true&characterEncoding=utf8&connectTimeout=30000&socketTimeout=60000&zeroDateTimeBehavior=convertToNull&useSSL=true&serverTimezone=GMT%2B8";

        dataSourceProperty.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSourceProperty.setUrl(dbUrl);
        dataSourceProperty.setUsername(dsProp.getUsername());
        dataSourceProperty.setPassword(dsProp.getPassword());

        return druidDataSourceCreator.createDataSource(dataSourceProperty);
    }

    DataSource createPostgreSQLDataSource(DataSourceProperties dsProp, String dbName) {
        DataSourceProperty dataSourceProperty = new DataSourceProperty();
        String dbUrl = "jdbc:postgresql://" + dsProp.getHost() + ":" + dsProp.getPort() + "/" + dbName + "?useUnicode=true&characterEncoding=UTF-8&allowMultiQueries=true&serverTimezone=Asia/Shanghai";

        dataSourceProperty.setDriverClassName("org.postgresql.Driver");
        dataSourceProperty.setUrl(dbUrl);
        dataSourceProperty.setUsername(dsProp.getUsername());
        dataSourceProperty.setPassword(dsProp.getPassword());

        return druidDataSourceCreator.createDataSource(dataSourceProperty);
    }

    DataSource createSQLiteDataSource(String db) {
        String rootPath = EnvUtils.getServerHomePath();
        Path dbPath = Paths.get(rootPath, "data", db + ".db").toAbsolutePath();
        File dir = dbPath.toFile().getParentFile();
        if (!dir.exists() && !dir.mkdirs()) {
            log.error("生成data目录失败，无法创建数据库");
        }

        DataSourceProperty dataSourceProperty = new DataSourceProperty();

        String dbUrl = "jdbc:sqlite:" + dbPath + "?date_string_format=yyyy-MM-dd HH:mm:ss";
        dataSourceProperty.setDriverClassName("org.sqlite.JDBC");
        dataSourceProperty.setUrl(dbUrl);

        SQLiteConfig config = new SQLiteConfig();

        config.setJournalMode(SQLiteConfig.JournalMode.WAL);
        config.setSynchronous(SQLiteConfig.SynchronousMode.FULL);
        config.setBusyTimeout(60000);
        config.enforceForeignKeys(true);

        DruidConfig druidConfig = dataSourceProperty.getDruid();
        //解决sqlite "database is locked"的问题
        druidConfig.setInitialSize(1);
        druidConfig.setMaxActive(1);
        druidConfig.setMinIdle(0);
        dataSourceProperty.getDruid().setConnectionProperties(config.toProperties());
        return druidDataSourceCreator.createDataSource(dataSourceProperty);
    }

    void migrateDataBase(DataSource dataSource, String dbName, String sqlPath) {
        try {
            org.flywaydb.core.api.configuration.Configuration configuration = Flyway.configure()
                    .dataSource(dataSource)
                    .baselineDescription("initByServer")
                    .baselineOnMigrate(true)
                    .validateOnMigrate(false)
                    .placeholderReplacement(false)
                    .locations(String.format("classpath:data/migration/%s", sqlPath),
                            String.format("filesystem:migration/%s", sqlPath));
            Flyway flyway = new Flyway(configuration);
            flyway.migrate();
        } catch (Exception e) {
            log.error("数据库" + dbName + "迁移出现异常", e);
            //出现异常，启动终止
            throw e;
        }
    }
}
