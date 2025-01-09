package com.zondy.mapgis.system.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.extra.mail.MailAccount;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zondy.mapgis.common.core.constant.ConfigConstants;
import com.zondy.mapgis.common.core.constant.UserConstants;
import com.zondy.mapgis.common.core.enums.CheckStatus;
import com.zondy.mapgis.common.core.utils.JsonUtils;
import com.zondy.mapgis.common.core.utils.MailUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.security.utils.SecurityUtils;
import com.zondy.mapgis.system.api.domain.SysEmailConfig;
import com.zondy.mapgis.system.api.domain.SysRegisterConfig;
import com.zondy.mapgis.system.api.domain.SysUser;
import com.zondy.mapgis.system.api.service.ISysUserService;
import com.zondy.mapgis.system.domain.SysRegisteredUser;
import com.zondy.mapgis.system.mapper.SysRegisteredUserMapper;
import com.zondy.mapgis.system.service.ISysConfigService;
import com.zondy.mapgis.system.service.ISysRegisteredUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户注册Service业务层处理
 *
 * @author mapgis
 * @date 2025-01-08
 */
@Service
public class SysRegisteredUserServiceImpl extends ServiceImpl<SysRegisteredUserMapper, SysRegisteredUser> implements ISysRegisteredUserService {
    @Autowired
    private SysRegisteredUserMapper sysRegisteredUserMapper;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysConfigService configService;

    /**
     * 查询用户注册列表
     *
     * @param sysRegisteredUser 用户注册
     * @return 用户注册
     */
    @Override
    public List<SysRegisteredUser> selectRegisteredUserList(SysRegisteredUser sysRegisteredUser) {
        List<SysRegisteredUser> sysRegisteredUserList = sysRegisteredUserMapper.selectListByDataScope(buildQueryWrapper(sysRegisteredUser));
        return sysRegisteredUserList;
    }

    /**
     * 校验用户名称是否唯一
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public boolean checkUserNameUnique(SysUser user) {
        SysRegisteredUser registeredUser = new SysRegisteredUser();
        registeredUser.setRegisteredUserName(user.getUserName());

        Long userId = StringUtils.isNull(registeredUser.getRegisteredUserId()) ? -1L : registeredUser.getRegisteredUserId();
        SysRegisteredUser info = sysRegisteredUserMapper.checkUserNameUnique(registeredUser.getRegisteredUserName());
        if (StringUtils.isNotNull(info) && info.getRegisteredUserId().longValue() != userId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 注册用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public boolean registerUser(SysUser user) {
        SysRegisteredUser registeredUser = new SysRegisteredUser();
        SysRegisteredUser.SysRegisteredInfo registeredInfo = new SysRegisteredUser.SysRegisteredInfo();

        registeredInfo.setEmail(user.getEmail());
        registeredInfo.setRoleIds(user.getRoleIds());
        registeredInfo.setPassword(user.getPassword());

        registeredUser.setRegisteredUserName(user.getUserName());
        registeredUser.setRegisteredNickName(user.getNickName());
        registeredUser.setDeptId(user.getDeptId());
        registeredUser.setCheckStatus(CheckStatus.CHECKING.getValue());
        registeredUser.setRegisteredInfo(JsonUtils.toJsonString(registeredInfo));

        return sysRegisteredUserMapper.insert(registeredUser) > 0;
    }

    /**
     * 审核注册用户
     *
     * @param sysRegisteredUserList 注册用户列表
     * @return 审核结果
     */
    public boolean checkRegisteredUserList(SysRegisteredUser[] sysRegisteredUserList) {
        String strConfig = configService.selectConfigValueByKey(ConfigConstants.CONFIG_KEY_SECURITY_REGISTER);
        SysRegisterConfig sysRegisterConfig = JsonUtils.parseObject(strConfig, SysRegisterConfig.class);
        MailAccount[] mailAccounts = new MailAccount[]{null};

        if (sysRegisterConfig.getEnabledEmailNotification()) {
            strConfig = configService.selectConfigValueByKey(ConfigConstants.CONFIG_KEY_SECURITY_EMAIL);
            SysEmailConfig sysEmailConfig = JsonUtils.parseObject(strConfig, SysEmailConfig.class);
            SysEmailConfig.SmtpServer smtpServer = sysEmailConfig.getSmtpServer();

            mailAccounts[0] = MailUtils.buildMailAccount(smtpServer.getHost(), smtpServer.getPort(), smtpServer.getSecureConnection(), smtpServer.getSenderEmail(),
                    smtpServer.getSenderName(), smtpServer.getUsername(), smtpServer.getPassword());
        }

        for (SysRegisteredUser registeredUser : sysRegisteredUserList) {
            registeredUser.setCheckUser(SecurityUtils.getUsername());
        }
        boolean result = updateBatchById(Arrays.stream(sysRegisteredUserList).collect(Collectors.toList()));

        if (result) {
            Arrays.stream(sysRegisteredUserList).forEach(registeredUser -> {
                SysRegisteredUser checkedRegisteredUser = getById(registeredUser.getRegisteredUserId());
                SysRegisteredUser.SysRegisteredInfo registeredInfo = JsonUtils.parseObject(checkedRegisteredUser.getRegisteredInfo(), SysRegisteredUser.SysRegisteredInfo.class);

                if (CheckStatus.fromValue(registeredUser.getCheckStatus()) == CheckStatus.APPROVED) {
                    SysRegisteredUser approvedRegisteredUser = checkedRegisteredUser;
                    SysUser sysUser = new SysUser();

                    sysUser.setUserName(approvedRegisteredUser.getRegisteredUserName());
                    sysUser.setNickName(approvedRegisteredUser.getRegisteredNickName());
                    sysUser.setDeptId(approvedRegisteredUser.getDeptId());
                    sysUser.setPassword(registeredInfo.getPassword());
                    sysUser.setEmail(registeredInfo.getEmail());
                    sysUser.setCreateBy(SecurityUtils.getUsername());

                    // 防止多处同时审核，需要判断用户名是否存在
                    if (userService.checkUserNameUnique(sysUser)) {
                        boolean registerResult = userService.insertUser(sysUser) > 0;

                        if (registerResult) {
                            Long userId = userService.selectUserByUserName(sysUser.getUserName()).getUserId();

                            if (StringUtils.isNotEmpty(registeredInfo.getRoleIds())) {
                                userService.insertUserAuth(userId, registeredInfo.getRoleIds());
                            }

                            if (StringUtils.isNotNull(mailAccounts[0]) && StringUtils.isNotBlank(sysUser.getEmail())) {
                                MailUtils.send(mailAccounts[0],
                                        sysUser.getEmail(), "MapGIS Boot - [通知]注册用户审核结果", buildEmailHTMLContent(approvedRegisteredUser.getRegisteredUserName(),
                                                SecurityUtils.getUsername(), DateUtil.formatDateTime(new Date()), "", true), true);
                            }
                        }
                    }
                } else {
                    if (StringUtils.isNotNull(mailAccounts[0]) && StringUtils.isNotBlank(registeredInfo.getEmail())) {
                        MailUtils.send(mailAccounts[0],
                                registeredInfo.getEmail(), "MapGIS Boot - [通知]注册用户审核结果", buildEmailHTMLContent(checkedRegisteredUser.getRegisteredUserName(),
                                        SecurityUtils.getUsername(), DateUtil.formatDateTime(new Date()), checkedRegisteredUser.getCheckInfo(), false), true);
                    }
                }
            });
        }

        return result;
    }

    private LambdaQueryWrapper<SysRegisteredUser> buildQueryWrapper(SysRegisteredUser query) {
        LambdaQueryWrapper<SysRegisteredUser> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(query.getRegisteredUserName()), SysRegisteredUser::getRegisteredUserName, query.getRegisteredUserName());
        lqw.like(StringUtils.isNotBlank(query.getRegisteredNickName()), SysRegisteredUser::getRegisteredNickName, query.getRegisteredNickName());
        lqw.eq(SysRegisteredUser::getCheckStatus, CheckStatus.CHECKING.getValue());
        return lqw;
    }

    private String buildEmailHTMLContent(String username, String checkUser, String checkTime, String reason, boolean isApproved) {
        String checkResult = isApproved ? "<span style='color:green;'>已通过审核</span>。" : "<span style='color:red;'>未能通过审核</span>。";
        String rejectReason = "";

        if (!isApproved) {
            rejectReason = "<br>"
                    + "<span>驳回意见：" + reason + "</span>";
        }

        String htmlContent = "<html><body>"
                + "<div >"
                + "<span>恭喜，您申请注册的账号 <span style='color:blue;'>" + username + "</span> " + checkResult + "</span>"
                + "<br>"
                + "<span>审核人：" + checkUser + "</span>"
                + "<br>"
                + "<span>审核时间：" + checkTime + "</span>"
                + rejectReason
                + "<br>"
                + "<br>"
                + "<span>此为系统邮件，请勿回复。</span>"
                + "<br>"
                + "</div>"
                + "</body></html>";

        return htmlContent;
    }
}
