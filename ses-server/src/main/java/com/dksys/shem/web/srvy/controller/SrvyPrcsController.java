package com.dksys.shem.web.srvy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.dksys.shem.web.srvy.service.SrvyPrcsService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class SrvyPrcsController {

	@Autowired
	private SrvyPrcsService srvyPrcsService;
	


	
}
