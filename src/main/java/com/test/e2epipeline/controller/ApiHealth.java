package com.test.e2epipeline.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
class ApiHealth{

    @GetMapping("/health")
    public ResponseEntity<String> getHealthCheck(){

        return new ResponseEntity<String>("Ok", HttpStatus.OK);

    }

}
