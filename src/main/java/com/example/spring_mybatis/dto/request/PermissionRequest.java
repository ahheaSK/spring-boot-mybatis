package com.example.spring_mybatis.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PermissionRequest {

    @NotBlank(message = "Code must not be blank")
    @Size(min = 2, max = 10)
    private String code;

    @Size(min = 5, max = 20)
    @NotBlank(message = "Name must not be blank")
    private String name;

    private String description;

}
