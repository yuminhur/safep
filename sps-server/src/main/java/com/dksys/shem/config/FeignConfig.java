package com.dksys.shem.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")
//@ComponentScan(basePackages = "com.dksys.shem.api.feign.client")
public class FeignConfig
{
//	@Bean
//    public FeignErrorDecoder ErrorDecoder() {
//        return new FeignErrorDecoder();
//    }
}

