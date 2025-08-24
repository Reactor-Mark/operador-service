package com.tuapp.operador_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(exclude = R2dbcAutoConfiguration.class)
@EnableFeignClients
public class OperadorServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(OperadorServiceApplication.class, args);
	}
}
