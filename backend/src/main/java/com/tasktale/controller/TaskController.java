package com.tasktale.controller;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;

@RestController 
public class TaskController {
    
    @GetMapping("/api/tasks")
    public  String getTasks(){
        return "hello";
    }
}
