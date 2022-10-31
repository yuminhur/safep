package com.dksys.shem.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import feign.okhttp.OkHttpClient;

@Configuration
//@EnableFeignClients(basePackages = "com.dksys.shem.api.feign.client")
//@ComponentScan(basePackages = "com.dksys.shem.api.feign.client")
public class FeignConfig
{
//	@Bean
//    public FeignErrorDecoder ErrorDecoder() {
//        return new FeignErrorDecoder();
//    }
	
//	/**
//     * Enable this bean if you want to setup HTTP proxy for ApacheHttpClient Feign Client
//     */
//    @Bean
//    public CloseableHttpClient feignClient() {
//      return HttpClientBuilder.create().setProxy(
//          new HttpHost(proxyHost, proxyPort)).build();
//    }
//    
//
//    /**
//     * Enable this bean if you want to setup HTTP proxy for OkHttpClient Feign Client
//     */
//    @Bean
//    public OkHttpClient okHttpClient() {
//      return new OkHttpClient.Builder()
//          .proxy(new Proxy(Proxy.Type.HTTP, 
//              new InetSocketAddress(proxyHost, proxyPort)))
//          .build();
//    }
}

