package com.cinema.cinema.service;

import com.cinema.cinema.dto.TheaterRevenueDTO;
import com.cinema.cinema.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {

    @Autowired
    private BookingRepository bookingRepository;

    public List<Map<String, Object>> getRevenuePerTheater() {

        List<TheaterRevenueDTO> dtos = bookingRepository.getTotalRevenuePerTheater();

        // Convert each DTO to a Map<String,Object>
        List<Map<String, Object>> result = new ArrayList<>();

        for (TheaterRevenueDTO dto : dtos) {
            Map<String, Object> map = new HashMap<>();
            map.put("theaterId", dto.getTheaterId());
            map.put("theaterName", dto.getTheaterName());
            map.put("totalRevenue", dto.getTotalRevenue());
            result.add(map);
        }

        return result;
    }
}