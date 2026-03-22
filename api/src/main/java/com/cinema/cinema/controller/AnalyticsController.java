package com.cinema.cinema.controller;

import com.cinema.cinema.dto.TheaterRevenueDTO;
import com.cinema.cinema.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/theaters")
    public List<Map<String, Object>> getAnalytics() {
        return analyticsService.getRevenuePerTheater();

    }
}