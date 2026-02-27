package com.irarrazabal.app_security.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping(path ="/welcome" )
public class WelcomeController {

@GetMapping
    public Map<String, String>welcome(){
        return Collections.singletonMap("message", "Welcome to Security");
    }
}
