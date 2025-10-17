package com.jmteamconsulting.sgps.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jmteamconsulting.sgps.model.entity.Document;
import com.jmteamconsulting.sgps.model.entity.User;
import com.jmteamconsulting.sgps.repository.DocumentRepository;
import com.jmteamconsulting.sgps.repository.UserRepository;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/")
public class Controller {
    @Autowired
    UserRepository userRepository;

    @Autowired
    DocumentRepository documentRepository;
    
    @GetMapping
    public ResponseEntity<String> root() {
        Document document = new Document();
        document.setNumber("XXXXXXXXXX");
        
        documentRepository.save(document);
        User user = new User();
        user.setDocument(document);
        userRepository.save(user);

        System.out.println("OK");

        return ResponseEntity.ok().build();
    }
}
