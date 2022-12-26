package com.dksys.shem.api.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/common/v1")
public class ApiV1Controller {
    private final Logger log = LogManager.getLogger(this.getClass());

    @GetMapping("heartbeat")
    public String input() {

        log.debug("heartbeat");
        return "{\"result\" : \"OK\"}";

    }


    @GetMapping("sendMailApi")
    public String sendMailApi() {
        return "sendMailApi";
    }


}
