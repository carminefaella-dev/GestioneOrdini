package com.example.esercitazione01.service.mapper;

import com.example.esercitazione01.controller.request.OrdineRequest;
import com.example.esercitazione01.controller.response.OrdineResponse;
import com.example.esercitazione01.repository.model.OrdineEntity;
import com.example.esercitazione01.service.dto.request.OrdineRequestDTO;
import com.example.esercitazione01.service.dto.response.OrdineResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class OrdineMapper {
    public abstract OrdineEntity toEntity(OrdineRequestDTO requestDTO);
    public abstract OrdineResponseDTO toDto(OrdineEntity entity);
    public abstract OrdineRequestDTO toServiceDto(OrdineRequest request);
    public abstract OrdineResponse toControllerResponse(OrdineResponseDTO dto);
}
