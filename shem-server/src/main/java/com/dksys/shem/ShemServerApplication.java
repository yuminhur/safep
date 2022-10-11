package com.dongkuk.eim;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ShemServerApplication
{	
	public static void main(String[] args) {
		SpringApplication.run(ShemServerApplication.class, args);
	}
}
