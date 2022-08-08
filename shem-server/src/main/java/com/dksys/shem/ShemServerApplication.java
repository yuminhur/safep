package com.dksys.shem;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;

//@Slf4j
@EnableScheduling
@SpringBootApplication
public class ShemServerApplication extends SpringBootServletInitializer {

	private static Logger log = LoggerFactory.getLogger(ShemServerApplication.class);
	
	public static void main(String[] args) {
		System.out.println("main main main main main main main main main main");
		log.info("main main main main main main main main main main ");
		
		SpringApplication.run(ShemServerApplication.class, args);
	}
	
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		System.out.println("configure configure configure configure configure configure configure ");
		log.info("configure configure configure configure configure configure configure ");
		
		return application.sources(ShemServerApplication.class);
	}
}
