package com.example.spring_mybatis.controller;

import com.example.spring_mybatis.service.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;

    @GetMapping
    public ResponseEntity getTest(){
        System.out.println("Test Controller 1");
        testService.test();
        return  null;
    }
//    -controller -> service -> service impl -> repository
}
