package com.zondy.mapgis.system.api.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.zondy.mapgis.common.core.annotation.Excel;
import com.zondy.mapgis.common.core.annotation.Excel.ColumnType;
import com.zondy.mapgis.common.core.annotation.Excel.Type;
import com.zondy.mapgis.common.core.annotation.Excels;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.spring.SpringUtils;
import com.zondy.mapgis.common.core.web.domain.TenantEntity;
import com.zondy.mapgis.common.core.xss.Xss;
import com.zondy.mapgis.system.api.service.ISysUserService;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户对象 sys_user
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@Schema(name = "用户信息业务对象")
public class SysUser extends TenantEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    @Excel(name = "用户序号", type = Type.EXPORT, cellType = ColumnType.NUMERIC, prompt = "样例：1")
    private Long userId;

    /**
     * 部门ID
     */
    @Schema(description = "部门ID")
    @Excel(name = "部门编号", type = Type.IMPORT, prompt = "样例：填写系统内部门的编号")
    private Long deptId;

    /**
     * 用户账号
     */
    @Schema(description = "用户账号")
    @Excel(name = "登录名称", prompt = "样例：zhangsan")
    @Xss(message = "用户账号不能包含脚本字符")
    @NotBlank(message = "用户账号不能为空")
    @Size(min = 0, max = 30, message = "用户账号长度不能超过30个字符")
    private String userName;

    /**
     * 用户昵称
     */
    @Schema(description = "用户昵称")
    @Excel(name = "用户名称", prompt = "样例：张三")
    @Xss(message = "用户昵称不能包含脚本字符")
    @Size(min = 0, max = 30, message = "用户昵称长度不能超过30个字符")
    private String nickName;

    /**
     * 用户邮箱
     */
    @Schema(description = "用户邮箱")
    @Excel(name = "用户邮箱", prompt = "样例：exampleuser@example.com")
    @Email(message = "邮箱格式不正确")
    @Size(min = 0, max = 50, message = "邮箱长度不能超过50个字符")
    private String email;

    /**
     * 手机号码
     */
    @Schema(description = "手机号码")
    @Excel(name = "手机号码", cellType = ColumnType.TEXT, prompt = "样例：+86 13800138000")
    @Size(min = 0, max = 11, message = "手机号码长度不能超过11个字符")
    private String phonenumber;

    /**
     * 用户性别
     */
    @Schema(description = "用户性别")
    @Excel(name = "用户性别", readConverterExp = "0=男,1=女,2=未知", prompt = "样例：填写男或者女")
    private String sex;

    /**
     * 用户头像
     */
    @Schema(description = "用户头像")
    private String avatar;

    /**
     * 密码
     */
    @Schema(description = "密码")
    private String password;

    /**
     * 帐号状态（0正常 1停用）
     */
    @Schema(description = "帐号状态（0正常 1停用）")
    @Excel(name = "帐号状态", readConverterExp = "0=正常,1=停用", prompt = "样例：填写正常或者停用")
    private String status;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @Schema(description = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    /**
     * 最后登录IP
     */
    @Schema(description = "最后登录IP")
    @Excel(name = "最后登录IP", type = Type.EXPORT)
    @JsonProperty("loginAddress")
    private String loginIp;

    /**
     * 最后登录时间
     */
    @Schema(description = "最后登录时间")
    @Excel(name = "最后登录时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss", type = Type.EXPORT)
    private Date loginDate;

    /**
     * 部门对象
     */
    @Schema(description = "部门对象")
    @Excels({
            @Excel(name = "部门名称", targetAttr = "deptName", type = Type.EXPORT)
    })
    private SysDept dept;

    /**
     * 角色对象
     */
    @Schema(description = "角色对象")
    private List<SysRole> roles;

    /**
     * 角色组
     */
    @Schema(description = "角色组")
    private Long[] roleIds;

    /**
     * 岗位组
     */
    @Schema(description = "岗位组")
    private Long[] postIds;

    /**
     * 角色ID
     */
    @Schema(description = "角色ID")
    private Long roleId;

    /**
     * 用户组对象
     */
    @Schema(description = "用户组对象")
    private List<SysUserGroup> userGroups;

    /**
     * 用户组
     */
    @Schema(description = "用户组")
    private Long[] userGroupIds;

    /**
     * 确认密码，用户新增用户自定义密码时
     */
    private String confirmPassword;

    public SysUser(Long userId) {
        this.userId = userId;
    }

    @JsonIgnore
    @Schema(description = "是否管理员")
    public boolean isAdmin() {
        return (roles != null && roles.stream().anyMatch(r -> r.isAdmin())) ||
                (userGroups != null && userGroups.stream().anyMatch(ug -> ug.getRoles() != null
                        && ug.getRoles().stream().anyMatch(r -> r.isAdmin())));
    }

    /**
     * 获取用户的全部角色，包括直接关联的角色、用户组间接关联的角色
     *
     * @return 角色列表
     */
    @JsonIgnore
    public List<SysRole> getAllRoles() {
        List<SysRole> roleList = new ArrayList<>();
        if (roles != null) {
            roleList.addAll(roles);
            List<Long> roleIdList = roles.stream().map(SysRole::getRoleId).collect(Collectors.toList());
            userGroups.forEach(userGroup ->
                    userGroup.getRoles().forEach(role -> {
                        if (roleIdList.stream().noneMatch(id ->
                                id.equals(role.getRoleId())
                        )) {
                            roleList.add(role);
                            roleIdList.add(roleId);
                        }
                    })
            );
        }
        return roleList;
    }

    public static boolean isAdmin(Long userId) {
        if (userId == null) {
            return false;
        }

        if (1L == userId) {
            return true;
        }

        ISysUserService userService = SpringUtils.getBean(ISysUserService.class);

        if (StringUtils.isNotNull(userService)) {
            SysUser user = userService.selectUserById(userId);
            if (StringUtils.isNotNull(user)) {
                return user.isAdmin();
            }
        }

        return false;
    }
}
