package com.security.basicauth.Controller;

import com.security.basicauth.Util.JWTutil;
import com.security.basicauth.entity.AuthRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    // This code for JWT token
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTutil jwTutil;

    @PostMapping("/authentication")
    public String generateToken(@RequestBody AuthRequest authRequest){
        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
            return JWTutil.generateToken(authRequest.getUsername());
        }catch (Exception e){
            throw e;
        }

    }
}
