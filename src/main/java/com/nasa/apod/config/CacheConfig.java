package com.nasa.apod.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager("apod");

        cacheManager.setCaffeine(
                Caffeine.newBuilder()
                        .expireAfterWrite(6, TimeUnit.HOURS)  // Cache expiry
                        .maximumSize(100)                     // Max items stored
        );

        return cacheManager;
    }
}
