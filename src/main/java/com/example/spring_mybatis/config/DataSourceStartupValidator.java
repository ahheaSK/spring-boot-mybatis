package com.example.spring_mybatis.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@Component
@Order(Integer.MIN_VALUE)
public class DataSourceStartupValidator implements ApplicationRunner {

    private final DataSource dataSource;

    public DataSourceStartupValidator (DataSource dataSource){
        this.dataSource = dataSource;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        try(Connection conn = dataSource.getConnection()){
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 1");
        }catch (Exception e){
            throw new IllegalStateException("Database connection failed at start up, Check URL , username and password", e);
        }

    }
}
