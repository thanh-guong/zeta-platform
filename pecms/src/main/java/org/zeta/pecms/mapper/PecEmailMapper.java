package org.zeta.pecms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.zeta.pecms.dto.request.PecEmailRequestDto;
import org.zeta.pecms.dto.response.PecEmailResponseDto;
import org.zeta.pecms.entity.PecEmail;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PecEmailMapper {
    PecEmailResponseDto toDto(PecEmail pecEmail);
    PecEmail toEntity(PecEmailRequestDto pecEmailResponseDto);
}
