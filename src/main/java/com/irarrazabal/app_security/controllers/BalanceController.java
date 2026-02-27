package com.irarrazabal.app_security.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping(path ="/balances" )
public class BalanceController {

    @GetMapping
    public Map<String, String> balance(){
        return Collections.singletonMap("message", "this is Balance");
    }
}
