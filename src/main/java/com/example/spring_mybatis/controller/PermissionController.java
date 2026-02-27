package com.example.spring_mybatis.controller;

import com.example.spring_mybatis.constants.ApiMessages;
import com.example.spring_mybatis.dto.request.PermissionRequest;
import com.example.spring_mybatis.dto.response.ApiResponse;
import com.example.spring_mybatis.service.PermissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
public class PermissionController {
    private final PermissionService permissionService;

    @PostMapping
    public ResponseEntity create(@Valid @RequestBody PermissionRequest request){
        Long id = permissionService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        null,
                        ApiMessages.CREATED_SUCCESS,
                        201
                ));
    }
}
