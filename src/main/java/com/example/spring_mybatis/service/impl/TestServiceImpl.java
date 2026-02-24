package com.example.spring_mybatis.service.impl;

import com.example.spring_mybatis.service.TestService;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService {
    @Override
    public void test() {
        System.out.println("Test Service");
    }
}
