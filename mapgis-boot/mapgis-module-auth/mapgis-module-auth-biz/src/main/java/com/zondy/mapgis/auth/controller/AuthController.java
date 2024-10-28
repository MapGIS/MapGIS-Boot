package com.zondy.mapgis.auth.controller;

import cn.hutool.core.util.StrUtil;
import com.zondy.mapgis.api.plugin.LoginExtension;
import com.zondy.mapgis.auth.api.domain.model.LoginBody;
import com.zondy.mapgis.auth.api.domain.model.RegisterBody;
import com.zondy.mapgis.auth.api.service.SysLoginService;
import com.zondy.mapgis.common.captcha.service.IValidateCodeService;
import com.zondy.mapgis.common.controllerprefix.annotation.ManagerRestController;
import com.zondy.mapgis.common.core.constant.TokenConstants;
import com.zondy.mapgis.common.core.utils.crypto.RsaUtils;
import com.zondy.mapgis.common.core.web.domain.AjaxResult;
import com.zondy.mapgis.system.api.domain.SysAuthExtraConfig;
import com.zondy.mapgis.system.api.domain.SysLoginConfig;
import com.zondy.mapgis.system.api.service.SysServiceProxy;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.pf4j.PluginManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.List;

/**
 * 授权
 *
 * @author xiongbo
 * @since 2022/3/15 18:00
 */
@Tag(name = "授权管理", description = "授权控制器")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@ManagerRestController("/auth")
public class AuthController {

    private final SysLoginService loginService;

    private final IValidateCodeService validateCodeService;

    private final SysServiceProxy sysServiceProxy;

    private final PluginManager pluginManager;

    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @Operation(summary = "登录方法")
    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody) {
        AjaxResult ajax = AjaxResult.success();
        // 生成令牌
        LoginBody decryptedLoginBody = new LoginBody();

        decryptedLoginBody.setUsername(StrUtil.cleanBlank(loginBody.getUsername()));
        try {
            decryptedLoginBody.setPassword(RsaUtils.decryptByPrivateKey(loginBody.getPassword()));
        } catch (Exception e) {
            decryptedLoginBody.setPassword(loginBody.getPassword());
        }
        decryptedLoginBody.setCode(loginBody.getCode());
        decryptedLoginBody.setUuid(loginBody.getUuid());

        String token = loginService.login(decryptedLoginBody);
        ajax.put(TokenConstants.TOKEN, token);
        return ajax;
    }

    /**
     * 自定义登录方法
     *
     * @param request 请求
     * @return 结果
     */
    @Operation(summary = "自定义登录方法")
    @PostMapping("/customLogin")
    public AjaxResult login(HttpServletRequest request) {
        AjaxResult ajax = AjaxResult.success();
        List<LoginExtension> extensions = pluginManager.getExtensions(LoginExtension.class);
        //获取优先级最高的那个扩展
        if (!extensions.isEmpty() && extensions.get(0) != null) {
            LoginExtension.UserInfo userInfo = extensions.get(0).getUserInfo(request);
            if (userInfo != null) {
                String username = userInfo.getUsername();
                // 生成令牌
                String token = null;
                try {
                    token = loginService.login(username);
                } catch (Exception ignored) {
                }
                // 登录失败，该用户不存在，如果该用户的自动注册属性为true，注册一个同名用户并重新登录
                if (token == null && userInfo.isAutoRegister()) {
                    // 若能获取到密码信息，则使用该密码注册用户，否则用初始密码
                    String password = userInfo.getPassword() != null ? userInfo.getPassword() : sysServiceProxy.getInitPasswordConfig();
                    // 注册账号
                    SysAuthExtraConfig oauthConfig = sysServiceProxy.getOAuthConfig();
                    Long[] userGroupIds = oauthConfig.getDefaultUserGroupIds();
                    loginService.register(username, password, userGroupIds, null);
                    // 重新登录
                    token = loginService.login(username);
                }
                if (token != null) {
                    ajax.put(TokenConstants.TOKEN, token);
                    return ajax;
                }
                return AjaxResult.error("token验证失败");
            }
            return AjaxResult.error("用户不存在");
        }
        return AjaxResult.error("token认证扩展插件获取异常");
    }


    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public AjaxResult register(@RequestBody RegisterBody registerBody) {
        // 用户注册
        registerBody.setUsername(StrUtil.cleanBlank(registerBody.getUsername()));
        try {
            registerBody.setPassword(RsaUtils.decryptByPrivateKey(registerBody.getPassword()));
            registerBody.setConfirmPassword(RsaUtils.decryptByPrivateKey(registerBody.getConfirmPassword()));
        } catch (Exception e) {
            // 解密异常空处理
        }

        loginService.register(registerBody);
        return AjaxResult.success();
    }

    /**
     * 生成验证码
     */
    @Operation(summary = "生成验证码")
    @GetMapping("/captchaImage")
    public AjaxResult createCaptcha() throws IOException {
        SysLoginConfig sysLoginConfig = sysServiceProxy.getLoginConfig();
        String captchaType = sysLoginConfig.getCaptchaType();

        return validateCodeService.createCaptcha(captchaType);
    }

    /**
     * 是否需要验证码
     */
    @Operation(summary = "是否需要验证码")
    @GetMapping("/isNeedCaptcha/{username}")
    public AjaxResult isNeedCaptcha(@PathVariable("username") String username) {
        AjaxResult ajax = AjaxResult.success();
        boolean isNeedCaptcha = loginService.isNeedCaptcha(username);
        ajax.put("isNeedCaptcha", isNeedCaptcha);
        return ajax;
    }
}
