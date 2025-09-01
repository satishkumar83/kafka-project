package com.example.config.sec;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("security.jwt")
@Data
public class SecConfig {
    private String secretKey;
    private String expirationTime;
}