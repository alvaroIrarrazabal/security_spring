package com.irarrazabal.app_security.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping(path ="/cards" )
public class CardControlers {


    @GetMapping
    public Map<String, String> card(){
        return Collections.singletonMap("message", "this is card");
    }
}
