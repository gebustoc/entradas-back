package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.model.Event;
import com.example.demo.model.EventRegistration;
import com.fasterxml.jackson.databind.ObjectMapper;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/")
public class Controller {
    

    @PostMapping("/create_object")
    public ResponseEntity<String> CreateObject(@RequestBody String objectString){
        Object sentObj = objectString;
        ObjectMapper parser = new ObjectMapper();

        try{
            parser.readValue(objectString, User.class);
            System.out.println("is a user :)");
            return ResponseEntity.ok("yipeee");
        }catch(Exception e){}

        try{
            parser.readValue(objectString, Event.class);
            System.out.println("is a event :)");
        }catch(Exception e){}

        try{
            parser.readValue(objectString, EventRegistration.class);
            System.out.println("is a event :)");
        }catch(Exception e){}
        return ResponseEntity.badRequest().build();
    }




}
