package com.example.gestioneOrdini.service.mapper;

import com.example.gestioneOrdini.controller.request.OrdineRequest;
import com.example.gestioneOrdini.controller.response.OrdineResponse;
import com.example.gestioneOrdini.repository.model.OrdineEntity;
import com.example.gestioneOrdini.service.dto.request.OrdineRequestDTO;
import com.example.gestioneOrdini.service.dto.response.OrdineResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public abstract class OrdineMapper {
    public abstract OrdineEntity toEntity(OrdineRequestDTO requestDTO);
    public abstract OrdineResponseDTO toDto(OrdineEntity entity);
    public abstract OrdineRequestDTO toServiceDto(OrdineRequest request);
    public abstract OrdineResponse toControllerResponse(OrdineResponseDTO dto);
}
