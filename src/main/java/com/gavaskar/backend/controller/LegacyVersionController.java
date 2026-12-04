package com.gavaskar.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/legacy/versions")
public class LegacyVersionController {

    /**
     * URI path versioning
     * */
    @GetMapping(path = {"","/","/v1"})//1.0.0 ->1.0.1->1.1.0 ->2.0.0
    public ResponseEntity<String> defaultPathVersion() {
        return ResponseEntity.ok("Response from default path version API 1.0.0");
    }

    @GetMapping(path = {"/v2"})
    public ResponseEntity<String> pathV2Version() {
        return ResponseEntity.ok("Response from path version API 2.0.0");
    }

    /**
     * Query param  versioning
     * */
    @GetMapping(params = "version=1")
    public ResponseEntity<String> queryParamVersion() {
        return ResponseEntity.ok("Response from queryParamVersion API 1.0.0");
    }

    @GetMapping(params = "version=2")
    public ResponseEntity<String> queryParamVersionV2() {
        return ResponseEntity.ok("Response from queryParamVersionV2 API 2.0.0");
    }


    /**
     * Header versioning
     * */
    @GetMapping(headers = "X-API-VERSION=1")
    public ResponseEntity<String> headerVersion() {
        return ResponseEntity.ok("Response from headerVersion API 1.0.0");
    }

    @GetMapping(headers = "X-API-VERSION=2")
    public ResponseEntity<String> headerVersionV2() {
        return ResponseEntity.ok("Response from headerVersionV2 API 2.0.0");
    }

    /**
     * Media Type Versioning
     * */
    @GetMapping(produces = "application/vnd.myapp.v1+json")
    public ResponseEntity<String> defaultMediaTypeVersion() {
        return ResponseEntity.ok("Response from defaultMediaTypeVersion API 1.0.0");
    }

    @GetMapping(produces = "application/vnd.myapp.v2+json")
    public ResponseEntity<String> mediaTypeVersion() {
        return ResponseEntity.ok("Response from mediaTypeVersionV2 API 2.0.0");
    }
}
