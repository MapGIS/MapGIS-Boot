package com.zondy.mapgis.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zondy.mapgis.system.domain.SysServiceToken;
import com.zondy.mapgis.system.dto.SysServiceTokenReqDTO;
import com.zondy.mapgis.system.dto.SysServiceTokenRespDTO;

import java.util.List;

/**
 * 服务令牌Service接口
 *
 * @author mapgis
 * @date 2024-11-24
 */
public interface ISysServiceTokenService extends IService<SysServiceToken> {
    /**
     * 查询服务令牌列表
     *
     * @param sysServiceTokenReqDTO 服务令牌传输请求对象
     * @return 服务令牌集合
     */
    public List<SysServiceTokenRespDTO> selectSysServiceTokenList(SysServiceTokenReqDTO sysServiceTokenReqDTO);

    /**
     * 根据服务令牌ID查询服务令牌
     *
     * @param serviceTokenId 服务令牌ID
     * @return 服务令牌
     */
    public SysServiceTokenRespDTO getSysServiceTokenById(Long serviceTokenId);

    /**
     * 新增服务令牌
     *
     * @param userId                用户ID
     * @param sysServiceTokenReqDTO 服务令牌传输请求对象
     * @return 新增结果
     */
    public boolean saveSysServiceToken(Long userId, SysServiceTokenReqDTO sysServiceTokenReqDTO);

    /**
     * 修改服务令牌
     *
     * @param sysServiceTokenReqDTO 服务令牌传输请求对象
     * @return 修改结果
     */
    public boolean updateSysServiceTokenById(SysServiceTokenReqDTO sysServiceTokenReqDTO);

    /**
     * 删除服务令牌
     *
     * @param serviceTokenIds 服务令牌ID集合
     * @return 删除结果
     */
    public boolean removeSysServiceTokenByIds(List<Long> serviceTokenIds);

    /**
     * 加载服务令牌缓存
     */
    public void loadingServiceTokenCache();
}
