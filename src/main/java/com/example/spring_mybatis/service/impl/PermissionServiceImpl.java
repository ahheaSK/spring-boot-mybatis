package com.example.spring_mybatis.service.impl;

import com.example.spring_mybatis.dto.request.PermissionRequest;
import com.example.spring_mybatis.dto.response.PermissionResponse;
import com.example.spring_mybatis.entity.Permission;
import com.example.spring_mybatis.mapper.PermissionMapper;
import com.example.spring_mybatis.service.PermissionService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionMapper permissionMapper;

    @Override
    public Long create(PermissionRequest request) {
        Permission enitty = new Permission();
        enitty.setCode(request.getCode());
        enitty.setName(request.getName());
        enitty.setDescription(request.getDescription());
        int insert = permissionMapper.insert(enitty);
        System.out.println(insert);
        return (long) insert;
    }

    @Override
    public Long update(Long id, PermissionRequest request) {
        return 0L;
    }

    @Override
    public PermissionResponse findById(Long id) {
        return null;
    }

    @Override
    public void deletedById(Long id) {

    }
}
