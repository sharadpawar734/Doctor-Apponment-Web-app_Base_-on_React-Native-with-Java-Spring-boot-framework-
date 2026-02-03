package com.example.Medikart.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JWTAuthenticationFilter {

    @Value("${jwt.auth.app}")
    private String appName;

    @Value("@${jwt.auth.secret_key}")
}
