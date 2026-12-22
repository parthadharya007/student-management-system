package com.studentmanagement.studentmanagementsystem.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagement.studentmanagementsystem.dto.LoginRequest;
import com.studentmanagement.studentmanagementsystem.security.JwtService;
@RestController
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthController(AuthenticationManager authenticationManager,JwtService jwtService){
        this.authenticationManager=authenticationManager;
        this.jwtService=jwtService;
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request){
        try{  
        Authentication authentication=authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(),
            request.getPassword())
        );
        String username=authentication.getName();
        String role=authentication.getAuthorities()
                                  .iterator().next()
                                  .getAuthority();
        String token=jwtService.generateToken(username,role);

        return ResponseEntity.ok(token);
    }
    catch(AuthenticationException e){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                             .body("Invalid username or password");
    }     

    }
}
