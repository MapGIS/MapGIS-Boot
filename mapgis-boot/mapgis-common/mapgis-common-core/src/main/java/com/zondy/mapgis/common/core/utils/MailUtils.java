package com.zondy.mapgis.common.core.utils;

import cn.hutool.extra.mail.MailAccount;
import cn.hutool.extra.mail.MailException;
import cn.hutool.extra.mail.MailUtil;
import com.zondy.mapgis.common.core.exception.ServiceException;

import java.io.File;

/**
 * 邮件工具类
 *
 * @author xiongbo
 * @since 2025/1/2 18:33
 */
public class MailUtils {
    static final String SECURE_CONNECTION_NONE = "NONE";
    static final String SECURE_CONNECTION_SSL = "SSL";
    static final String SECURE_CONNECTION_STARTTLS = "STARTTLS";

    /**
     * 构建邮件账户对象
     *
     * @param host             SMTP 地址
     * @param port             SMTP 端口
     * @param secureConnection 安全协议
     * @param senderEmail      发件人邮箱地址
     * @param senderName       发件人显示名称
     * @param username         用户账号
     * @param password         用户密码
     * @return 邮件账户对象
     */
    public static MailAccount buildMailAccount(String host, String port, String secureConnection, String senderEmail, String senderName,
                                               String username, String password) {
        MailAccount account = new MailAccount();

        account.setHost(host);
        account.setPort(Integer.parseInt(port));
        account.setAuth(true);
        account.setUser(username);
        account.setPass(password);

        if (StringUtils.isNotBlank(senderName)) {
            account.setFrom(senderName + "<" + senderEmail + ">");
        } else {
            account.setFrom(senderEmail);
        }
        if (secureConnection.equalsIgnoreCase(SECURE_CONNECTION_SSL)) {
            // ssl方式发送
            account.setSslEnable(true);
            // 解决jdk8之后默认禁用部分tls协议，导致邮件发送失败的问题
            account.setSslProtocols("TLSv1 TLSv1.1 TLSv1.2");
        } else if (secureConnection.equalsIgnoreCase(SECURE_CONNECTION_STARTTLS)) {
            // 使用STARTTLS安全连接
            account.setStarttlsEnable(true);
            // 解决jdk8之后默认禁用部分tls协议，导致邮件发送失败的问题
            account.setSslProtocols("TLSv1 TLSv1.1 TLSv1.2");
        }

        return account;
    }

    /**
     * 发送邮件
     *
     * @param account 邮件账户对象
     * @param to      收件人地址列表，逗号隔开
     * @param subject 主题
     * @param content 内容
     * @param isHtml  是否是HMTL格式
     * @param files   附件列表
     */
    public static void send(MailAccount account, String to, String subject, String content, boolean isHtml, File... files) {
        try {
            MailUtil.send(account, to, subject, content, isHtml, files);
        } catch (MailException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public static void testSend(MailAccount account) {
        send(account, account.getFrom(), "MapGIS Boot - SMTP 服务器配置有效性测试", "恭喜，SMTP 服务器配置通过有效性测试！", false);
    }
}
