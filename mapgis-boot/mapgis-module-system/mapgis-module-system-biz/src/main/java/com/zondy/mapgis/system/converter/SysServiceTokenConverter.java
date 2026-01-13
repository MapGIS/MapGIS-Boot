package com.zondy.mapgis.system.converter;

import com.zondy.mapgis.system.domain.SysServiceToken;
import com.zondy.mapgis.system.dto.SysServiceTokenReqDTO;
import com.zondy.mapgis.system.dto.SysServiceTokenRespDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * 系统转换器
 *
 * @author xiongbo
 * @since 2026/1/4 15:15
 */
@Mapper
public interface SysServiceTokenConverter {
    SysServiceTokenConverter INSTANCE = Mappers.getMapper(SysServiceTokenConverter.class);

    @Mapping(source = "token", target = "tokenValue")
    SysServiceTokenRespDTO doToDto(SysServiceToken sysServiceToken);

    @Mapping(target = "userId", ignore = true)
    @Mapping(source = "tokenValue", target = "token")
    SysServiceToken dtoToDo(SysServiceTokenReqDTO sysServiceTokenReqDTO);
}
