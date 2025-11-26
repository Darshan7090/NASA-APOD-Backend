package com.nasa.apod.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.nasa.apod.model.ApodResponse;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class ApodService {

    @Value("${nasa.api.key}")
    private String apiKey;

    @Value("${nasa.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    // Fetch APOD by a specific date (cached)
    @Cacheable("apod")
    public ApodResponse getApodByDate(String date) {

        String url = apiUrl + "?api_key=" + apiKey + "&date=" + date;

        return restTemplate.getForObject(url, ApodResponse.class);
    }

    // Fetch today's APOD
    public ApodResponse getTodayApod() {

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        return getApodByDate(today);
    }
}
