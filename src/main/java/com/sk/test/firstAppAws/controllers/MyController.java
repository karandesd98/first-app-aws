package com.sk.test.firstAppAws.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @GetMapping("/getMsg.json")
    public ResponseEntity<String> getWelcomeMsgFromAws(){
        return ResponseEntity.ok("Welcome to IT business from aws");
    }

}
