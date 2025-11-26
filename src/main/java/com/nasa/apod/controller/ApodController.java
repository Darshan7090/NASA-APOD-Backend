package com.nasa.apod.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nasa.apod.model.ApodResponse;
import com.nasa.apod.service.ApodService;

@RestController
@RequestMapping("/api/apod")
public class ApodController {

	private final ApodService apodService;

    public ApodController(ApodService apodService) {
        this.apodService = apodService;
    }

    @GetMapping("/today")
    public ApodResponse getToday() {
        return apodService.getTodayApod();
    }

    @GetMapping("/{date}")
    public ApodResponse getByDate(@PathVariable String date) {
        return apodService.getApodByDate(date);
    }
}
