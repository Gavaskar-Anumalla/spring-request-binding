package com.gavaskar.backend.controller;

import com.gavaskar.backend.dto.UserRequestDTO;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class DummyController {

    /**
     * Handles requests with an optional path variable.
     *
     * To make a @PathVariable optional in Spring:
     * 1. Map multiple URL patterns in @GetMapping (one with the variable, one without).
     * 2. Set @PathVariable(required = false) or Optional<T> so Spring injects null when {postId} is omitted.
     */
    @GetMapping({"/api/dummy/users/{userId}/posts/{postId}","/api/dummy/users/{userId}"})
    public String searchUserPostsWithMultiPathVariables(@PathVariable String userId,
                                                        @PathVariable(required = false) String postId) {
        StringBuilder response = new StringBuilder();

        if (postId != null) {
            response.append("User with userId: ")
                    .append(userId)
                    .append(" and postId: ")
                    .append(postId);
        }else {
            response.append("User with userId: " + userId);
        }

        return response.toString();
    }

    /**
    *  Custom Variable Name - If the URL Placeholder name and Java Parameter name differs,then
    *  we can pass the name explicitly. Otherwise spring throws an exception
    * */

    /**
     * Custom Path Variable Name:
     * Explicitly maps the URL placeholder {userId} to a differently named Java parameter (customerId).
     * If the names differ and no explicit name is provided (via name = "userId" or shorthand @PathVariable("userId")),
     * Spring throws a MissingPathVariableException at runtime.
     */
    @GetMapping({"/api/v2/dummy/users/{userId}"})
    public String searchUserWithCustomVariableName(@PathVariable(name = "userId") String customerId) {
        return  "User with userId: " + customerId;
    }

    @GetMapping({"/api/v3/dummy/users/{userId}"})
    public String searchUserWithMandVariableName(@PathVariable String userId) {
        return  "User with userId: " + userId;
    }

    /**
     *  Multiple Path Variables  - Include multiple placeholders and bind each one with @PathVaiable
     *  annotation or use Map<String,String> to collect all at once.
     *
     * When there are more than 2 Path variables ,if we use multiple @PathVariable annotations
     * it makes code hard to maintain. Better approach is to use Map<String,String> to collect all at once
     * */
    /**
     * Multiple Path Variables using Map<String, String>:
     * Collects all URI template variables into a single Map, keeping the method signature
     * concise when an endpoint has many path variables.
     *
     * Trade-offs to keep in mind:
     * - All values are bound as Strings (no automatic type conversion to Long, UUID, etc.).
     * - Typos in map keys (e.g., pathVariableMap.get("userId")) silently return null instead of failing fast.
     */
    @GetMapping({"/api/v2/dummy/users/{userId}/posts/{postId}"})
    public  String searchUserPosts(@PathVariable Map<String,String> pathVariableMap) {
        return "User with userId: " + pathVariableMap.get("userId")+"and postId: "+pathVariableMap.get("postId");
    }

    /**
     *  /api/dummy/users?name=Gavaskar&gender=M
     *
     * */

    @GetMapping(path = "/api/dummy/users")
    public String searchUserWithQueryParams(@RequestParam String name, @RequestParam String gender){
        return "User with Query param name: " + name + " and gender: " + gender;
    }

    @GetMapping(path = "/api/dummy/v2/users")
    public String searchUserWithOptionalQueryParams(@RequestParam String name, @RequestParam(required = false,defaultValue = "Male") String gender){
        return "User with Query param name: " + name + " and gender: " + gender;
    }


    @GetMapping(path = "/api/dummy/v3/users")
    public String searchUserWithCustomQueryParams(@RequestParam(name = "name") String userName, @RequestParam(name = "gender") String sex){
        return "User with Query param name: " + userName + " and gender: " + sex;
    }


    @GetMapping("/headers")
    public String readRequestHeaders(@RequestHeader(name = "User-Agent") String userAgent,
                                     @RequestHeader(name = "User-Location", required = false,defaultValue = "Hyderabad") String userLocation){
        return  "Received Request Headers: "+userAgent+" "+userLocation;
    }

    @GetMapping("/headers/map")
    public String readRequestHeadersMap(@RequestHeader Map<String,String> requestHeadersMap ){
        return  "Received Request Headers: "+requestHeadersMap.get("User-Agent")+" "+requestHeadersMap.get("User-Location");
    }

    @GetMapping("/headers/http-headers")
    public String readRequestHttpHeaders(@RequestHeader HttpHeaders httpHeaders){
        return  "Received Request Headers: "+httpHeaders.get("User-Agent")+" "+httpHeaders.get("User-Location");
    }


    @PostMapping(path = "/api/dummy/users")
    public String createUser(@RequestBody UserRequestDTO userRequestDTO){

        return  "Created User with Details: "+userRequestDTO.toString();
    }

    @PostMapping(path = "/api/v2/users")
    public ResponseEntity<UserRequestDTO> createUserI(@RequestBody UserRequestDTO userRequestDTO){

//        return  new ResponseEntity<>(userRequestDTO, HttpStatus.CREATED);

//        return ResponseEntity.status(HttpStatus.CREATED)
//                .header("User-Location", "Hyderabad")
//                .body(userRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userRequestDTO);

//        return ResponseEntity.created(URI.create("")).body(userRequestDTO);

    }


}
