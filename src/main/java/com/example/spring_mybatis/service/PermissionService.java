package com.example.spring_mybatis.service;

import com.example.spring_mybatis.dto.request.PermissionRequest;
import com.example.spring_mybatis.dto.response.PermissionResponse;

public interface PermissionService {
    Long create (PermissionRequest request);
    Long update (Long id, PermissionRequest request);
    PermissionResponse findById(Long id);
    void  deletedById(Long id);
}
