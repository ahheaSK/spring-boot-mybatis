package com.example.spring_mybatis.mapper.dto;
import com.example.spring_mybatis.dto.request.PermissionRequest;
import com.example.spring_mybatis.dto.response.PermissionResponse;
import com.example.spring_mybatis.entity.Permission;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PermissionDtoMapper {

    @Mapping(target = "id", ignore = true)
    Permission toEntity(PermissionRequest request);

    PermissionResponse toDTO(Permission permission);

    @Mapping(target = "id", ignore = true)
    void  updateEntity(@MappingTarget Permission target, PermissionRequest request);

}
