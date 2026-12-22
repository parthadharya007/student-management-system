package com.studentmanagement.studentmanagementsystem.controller;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.studentmanagement.studentmanagementsystem.dto.LoginRequest;
import com.studentmanagement.studentmanagementsystem.security.JwtService;

@ExtendWith(MockitoExtension.class)
public class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthController authController;

    @Test 
    void loginSuccesful(){
        LoginRequest request=new LoginRequest();
        request.setUsername("Rahul");
        request.setPassword("pswrd");

        Authentication authentication=mock(Authentication.class);
        when(authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword())
        )).thenReturn(authentication);
       
        when(authentication.getName()).thenReturn("Rahul");
        GrantedAuthority authority=new SimpleGrantedAuthority("ROLE_ADMIN");
        doReturn(java.util.List.of(authority)).when(authentication).getAuthorities();
        when(jwtService.generateToken("Rahul", "ROLE_ADMIN")).thenReturn("fake-jwt-token");
        ResponseEntity<String> response=authController.login(request);
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals("fake-jwt-token",response.getBody());
        verify(authenticationManager).authenticate(
            new UsernamePasswordAuthenticationToken("Rahul" , "pswrd"));
        
        verify(jwtService).generateToken("Rahul", "ROLE_ADMIN");
    }
    @Test 
    void loginFailed(){
        LoginRequest request=new LoginRequest();
        request.setUsername("Rahul");
        request.setPassword("wrngpasswrd");
        when(authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword())
        )).thenThrow(new BadCredentialsException("Invalid Credentials"));

        ResponseEntity<String> response=authController.login(request);
        assertEquals(HttpStatus.UNAUTHORIZED,response.getStatusCode());
        assertEquals("Invalid username or password",response.getBody());
        verify(authenticationManager).authenticate(
            new UsernamePasswordAuthenticationToken("Rahul","wrngpasswrd")
        );
        verify(jwtService,never()).generateToken(anyString(), anyString());
    }

}
