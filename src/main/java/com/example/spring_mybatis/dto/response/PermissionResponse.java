package com.example.spring_mybatis.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PermissionResponse {
    private Long id;
    private String code;
    private String name;
    private String description;

}
