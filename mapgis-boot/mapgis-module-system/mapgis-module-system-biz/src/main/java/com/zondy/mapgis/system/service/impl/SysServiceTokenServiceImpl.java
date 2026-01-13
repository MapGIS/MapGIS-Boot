package com.zondy.mapgis.system.service.impl;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.google.common.base.Strings;
import com.zondy.mapgis.common.cache.service.ICacheService;
import com.zondy.mapgis.common.core.constant.CacheConstants;
import com.zondy.mapgis.common.core.constant.SecurityConstants;
import com.zondy.mapgis.common.core.utils.JsonUtils;
import com.zondy.mapgis.common.core.utils.JwtUtils;
import com.zondy.mapgis.common.core.utils.PageConvertUtils;
import com.zondy.mapgis.common.core.utils.StringUtils;
import com.zondy.mapgis.common.core.utils.crypto.HashUtils;
import com.zondy.mapgis.common.core.utils.uuid.IdUtils;
import com.zondy.mapgis.system.converter.SysServiceTokenConverter;
import com.zondy.mapgis.system.domain.SysServiceToken;
import com.zondy.mapgis.system.dto.SysServiceTokenReqDTO;
import com.zondy.mapgis.system.dto.SysServiceTokenRespDTO;
import com.zondy.mapgis.system.mapper.SysServiceTokenMapper;
import com.zondy.mapgis.system.service.ISysServiceTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 服务令牌Service业务层处理
 *
 * @author mapgis
 * @date 2024-11-24
 */
@Service
public class SysServiceTokenServiceImpl extends ServiceImpl<SysServiceTokenMapper, SysServiceToken> implements ISysServiceTokenService {
    @Autowired
    private SysServiceTokenMapper sysServiceTokenMapper;

    @Autowired
    private ICacheService cacheService;

    /**
     * 查询服务令牌列表
     *
     * @param sysServiceTokenReqDTO 服务令牌传输请求对象
     * @return 服务令牌集合
     */
    @Override
    public List<SysServiceTokenRespDTO> selectSysServiceTokenList(SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        List<SysServiceToken> list = sysServiceTokenMapper.selectJoinList(SysServiceToken.class, buildQueryWrapper(sysServiceTokenReqDTO));

        return PageConvertUtils.convertPage(list, SysServiceTokenConverter.INSTANCE::doToDto);
    }

    /**
     * 根据服务令牌ID查询服务令牌
     *
     * @param serviceTokenId 服务令牌ID
     * @return 服务令牌
     */
    @Override
    public SysServiceTokenRespDTO getSysServiceTokenById(Long serviceTokenId) {
        return SysServiceTokenConverter.INSTANCE.doToDto(getById(serviceTokenId));
    }

    /**
     * 新增服务令牌
     *
     * @param userId                用户ID
     * @param sysServiceTokenReqDTO 服务令牌传输请求对象
     * @return 新增结果
     */
    @Override
    public boolean saveSysServiceToken(Long userId, SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        String token = createToken(userId, sysServiceTokenReqDTO.getUserName());

        SysServiceToken sysServiceToken = SysServiceTokenConverter.INSTANCE.dtoToDo(sysServiceTokenReqDTO);

        sysServiceToken.setUserId(userId);
        sysServiceToken.setToken(token);

        if (Integer.parseInt(sysServiceTokenReqDTO.getDuration()) != 0) {
            sysServiceToken.setExpireTime(new DateTime(DateUtil.offset(DateTime.now(), DateField.DAY_OF_MONTH, Integer.parseInt(sysServiceTokenReqDTO.getDuration()))));
        }

        final boolean result = save(sysServiceToken);

        if (result) {
            refreshServiceTokenCache(SysServiceTokenConverter.INSTANCE.doToDto(sysServiceToken));
        }

        return result;
    }

    /**
     * 修改服务令牌
     *
     * @param sysServiceTokenReqDTO 服务令牌传输请求对象
     * @return 修改结果
     */
    @Override
    public boolean updateSysServiceTokenById(SysServiceTokenReqDTO sysServiceTokenReqDTO) {
        Date expireTime = null;

        if (StrUtil.isNotBlank(sysServiceTokenReqDTO.getDuration()) && Integer.parseInt(sysServiceTokenReqDTO.getDuration()) != 0) {
            expireTime = DateUtil.offset(DateTime.now(), DateField.DAY_OF_MONTH, Integer.parseInt(sysServiceTokenReqDTO.getDuration()));
        }

        LambdaUpdateWrapper<SysServiceToken> updateWrapper = new LambdaUpdateWrapper<SysServiceToken>()
                .set(sysServiceTokenReqDTO.getLimitType() != null, SysServiceToken::getLimitType, sysServiceTokenReqDTO.getLimitType())
                .set(StrUtil.isNotBlank(sysServiceTokenReqDTO.getDuration()), SysServiceToken::getExpireTime, expireTime)
                .set(!Strings.isNullOrEmpty(sysServiceTokenReqDTO.getLimitInfo()), SysServiceToken::getLimitInfo, sysServiceTokenReqDTO.getLimitInfo())
                .set(!Strings.isNullOrEmpty(sysServiceTokenReqDTO.getDuration()), SysServiceToken::getDuration, sysServiceTokenReqDTO.getDuration())
                .set(sysServiceTokenReqDTO.getDisabled() != null, SysServiceToken::getDisabled, sysServiceTokenReqDTO.getDisabled())
                .set(sysServiceTokenReqDTO.getTotalCount() != null, SysServiceToken::getTotalCount, sysServiceTokenReqDTO.getTotalCount())
                .eq(SysServiceToken::getServiceTokenId, sysServiceTokenReqDTO.getServiceTokenId());

        final int row = sysServiceTokenMapper.update(updateWrapper);

        if (row > 0) {
            final SysServiceTokenReqDTO tempSysServiceTokenReqDTO = new SysServiceTokenReqDTO();

            tempSysServiceTokenReqDTO.setServiceTokenId(sysServiceTokenReqDTO.getServiceTokenId());
            final List<SysServiceTokenRespDTO> list = selectSysServiceTokenList(tempSysServiceTokenReqDTO);

            if (list != null && list.size() > 0) {
                refreshServiceTokenCache(list.get(0));
            }
        }

        return row > 0;
    }

    @Override
    public boolean removeSysServiceTokenByIds(List<Long> serviceTokenIds) {
        removeServiceTokenCache(serviceTokenIds);

        return removeByIds(serviceTokenIds);
    }

    @Override
    public void loadingServiceTokenCache() {
        final List<SysServiceTokenRespDTO> sysServiceTokenRespDTOS = selectSysServiceTokenList(new SysServiceTokenReqDTO());

        for (SysServiceTokenRespDTO sysServiceTokenRespDTO : sysServiceTokenRespDTOS) {
            cacheService.setCacheObject(getCacheKey(sysServiceTokenRespDTO.getTokenValue()), JsonUtils.toJsonString(sysServiceTokenRespDTO));
        }
    }

    private MPJLambdaWrapper<SysServiceToken> buildQueryWrapper(SysServiceTokenReqDTO query) {
        MPJLambdaWrapper<SysServiceToken> wrapper = new MPJLambdaWrapper<>("s");
        wrapper.selectAll(SysServiceToken.class)
                .selectAs("u.user_name", SysServiceToken::getUserName)
                .leftJoin("sys_userdef u on u.user_id = s.user_id")
                .like(StringUtils.isNotBlank(query.getTokenValue()), SysServiceToken::getToken, query.getTokenValue())
                .like(StringUtils.isNotBlank(query.getUserName()), "u.user_name", query.getUserName())
                .eq(StringUtils.isNotNull(query.getServiceTokenId()) && query.getServiceTokenId() != 0L, SysServiceToken::getServiceTokenId, query.getServiceTokenId())
                .orderByDesc(SysServiceToken::getCreateTime);

        return wrapper;
    }

    private void refreshServiceTokenCache(SysServiceTokenRespDTO sysServiceTokenRespDTO) {
        cacheService.setCacheObject(getCacheKey(sysServiceTokenRespDTO.getTokenValue()), JsonUtils.toJsonString(sysServiceTokenRespDTO));
    }

    private void removeServiceTokenCache(List<Long> serviceTokenIds) {
        final List<SysServiceToken> sysServiceTokens = listByIds(serviceTokenIds);

        for (SysServiceToken sysServiceToken : sysServiceTokens) {
            cacheService.deleteObject(getCacheKey(sysServiceToken.getToken()));
        }
    }

    private String createToken(Long userId, String userName) {
        String token = IdUtils.fastUUID();

        // Jwt存储信息
        Map<String, Object> claimsMap = new HashMap<>();

        claimsMap.put(SecurityConstants.USER_KEY, token);
        claimsMap.put(SecurityConstants.DETAILS_USER_ID, userId);
        claimsMap.put(SecurityConstants.DETAILS_USERNAME, userName);

        // 生成token
        return JwtUtils.createToken(claimsMap);
    }

    private String getCacheKey(String token) {
        String secureToken = HashUtils.sha256Hex(token);

        return CacheConstants.SYS_SERVICE_TOKEN_KEY + secureToken;
    }
}
