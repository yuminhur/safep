package com.dksys.shem.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/common/v1")
public class ApiV1Controller
{
	@GetMapping("heartbeat")
	public String input() {
			
		log.debug("heartbeat");
		return "{\"result\" : \"OK\"}";

	}
}
