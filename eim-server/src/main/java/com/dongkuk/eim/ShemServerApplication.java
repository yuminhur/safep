package com.dongkuk.eim;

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
