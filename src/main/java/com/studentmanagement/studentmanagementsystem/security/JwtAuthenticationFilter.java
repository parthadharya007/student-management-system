package com.studentmanagement.studentmanagementsystem.security;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.studentmanagement.studentmanagementsystem.service.CustomUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import java.io.IOException;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final CustomUserDetailsService  userDetailsService;
    public JwtAuthenticationFilter(JwtService jwtService , CustomUserDetailsService userDetailsService){
        this.jwtService=jwtService;
        this.userDetailsService=userDetailsService;
    }
    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain)throws ServletException,IOException{
            String authHeader=request.getHeader("Authorization");

            if(authHeader!=null && authHeader.startsWith("Bearer ")){  
                String token=authHeader.substring(7);
                String username=jwtService.extractUsername(token);
                UserDetails userdetails=userDetailsService.loadUserByUsername(username);
                
                UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken
                (userdetails, null,userdetails.getAuthorities()) ;
                
                SecurityContextHolder.getContext().setAuthentication(authentication);

            }
            filterChain.doFilter(request,response);
          
        }
    

}





