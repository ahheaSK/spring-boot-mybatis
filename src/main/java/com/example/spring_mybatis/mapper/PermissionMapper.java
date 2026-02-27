package com.example.spring_mybatis.mapper;

import com.example.spring_mybatis.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PermissionMapper {
    int insert(Permission permission);
}
