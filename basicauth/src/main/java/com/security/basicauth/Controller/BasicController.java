package com.security.basicauth.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicController {

    @GetMapping("/api/basic")
    public String hello(){
        return "hello, Basic Auth:";
    }

    // get the current login user
    @GetMapping("/api/profile")
    public String getUserProfile(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return "Logged in user: " + auth.getName();
    }
}
