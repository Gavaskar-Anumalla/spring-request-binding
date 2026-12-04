package com.gavaskar.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping(path ="/api/versions/{v}" )
@RequestMapping(path ="/api/versions" )
public class VersionController {

    @GetMapping(version = "1.0")
    public ResponseEntity<String> defaultVersion() {
        return ResponseEntity.ok("Response from version API 1.0.0");
    }

//    @GetMapping(version = "2.0")
    @GetMapping(version = "2.0+")
    public ResponseEntity<String> v2Version() {
        return ResponseEntity.ok("Response from version API 2.0.0");
    }
}
