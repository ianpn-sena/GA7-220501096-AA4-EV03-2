package com.jmteamconsulting.sgps.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/")
public class Controller {
    @GetMapping("setup")
    public ResponseEntity<String> setup() {
        System.out.println("OK!");
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<String> root() {
        System.out.println("OK!");
        return ResponseEntity.ok().build();
    }
}
