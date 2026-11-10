package com.ticketbooking.modules.media.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Configuration
@Getter
@Setter
@ConfigurationProperties(prefix = "cloudflare.r2")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class R2Properties {
    String endpoint;
    String bucketName;
    String publicUrl;
    String accessKey;
    String secretKey;
}
