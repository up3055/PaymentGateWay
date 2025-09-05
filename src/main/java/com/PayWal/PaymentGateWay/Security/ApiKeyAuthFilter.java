package com.PayWal.PaymentGateWay.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class ApiKeyAuthFilter extends OncePerRequestFilter {

    private  final String expectedKey;
    public ApiKeyAuthFilter(String expectedKey){
        this.expectedKey = expectedKey;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String apiKey = request.getHeader("X-API-KEY");
        if(expectedKey != null && !expectedKey.isBlank()){
            if((apiKey == null) || !expectedKey.equals(apiKey)){
                throw  new BadCredentialsException("Invalid API Key");
            }
        }

        filterChain.doFilter(request , response);
    }
}
