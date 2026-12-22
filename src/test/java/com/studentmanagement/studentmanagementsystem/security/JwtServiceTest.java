package com.studentmanagement.studentmanagementsystem.security;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
public class JwtServiceTest {
    private JwtService jwtService;

    @BeforeEach
    void setup() throws Exception{
        jwtService=new JwtService();
        Field secretField=JwtService.class.getDeclaredField("secret");
        secretField.setAccessible(true);
        secretField.set(jwtService,"NTIzMDO2Nzg5MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTI=");
    }
    @Test 
    void shouldGenerateJwtToken(){
        String token=jwtService.generateToken("Rahul", "ROLE-ADMIN");
        assertNotNull(token);
    }
    @Test
    void shouldExtractUsernameFromToken(){
        String token=jwtService.generateToken("Rahul","ROLE-ADMIN");
        String username=jwtService.extractUsername(token);
        assertEquals("Rahul",username);
    }
    @Test
    void testMockito(){   
    AuthenticationManager authenticationManager=mock(AuthenticationManager.class);
    System.out.println(authenticationManager);
    Authentication authentication=mock(Authentication.class);

    when(authenticationManager.authenticate(new UsernamePasswordAuthenticationToken("Rahul","password"))).
    thenReturn(authentication);
    when(authentication.getName()).thenReturn("Rahul");
    
    }

}
