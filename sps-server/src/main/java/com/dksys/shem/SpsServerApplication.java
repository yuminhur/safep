package com.dksys.shem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
//@EnableFeignClients(basePackages = "com.dksys.shem.api.feign")
//@EnableFeignClients
public class SpsServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpsServerApplication.class, args);
	}

}
