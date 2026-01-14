package com.cinema.cinema.service;

import com.cinema.cinema.model.Seat;
import com.cinema.cinema.model.Theater;
import com.cinema.cinema.repository.SeatRepository;
import com.cinema.cinema.repository.TheaterRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TheaterService {
    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private SeatRepository seatRepository;

    public List<Theater> getAllTheaters() {
        return theaterRepository.findAll();
    }

    @Transactional
    public Theater addTheater(Theater theater) {

        Theater savedTheater = theaterRepository.save(theater);
        char startRow = 'A';
        char endRow = 'C';
        int seatsPerRow = 8;

        List<Seat> seats = new ArrayList<>();
        for (char row = startRow; row <= endRow; row++) {
            for (int seatNum = 1; seatNum <= seatsPerRow; seatNum++) {

                Seat seat = new Seat();
                seat.setTheaterId(savedTheater.getId());
                seat.setRowNumber(String.valueOf(row));
                seat.setSeatNumber(String.valueOf(seatNum));
                seat.setCreatedAt(LocalDateTime.now());
                seat.setUpdatedAt(LocalDateTime.now());
                seats.add(seat);
            }
        }

        // 3️⃣ Bulk save seats
        seatRepository.saveAll(seats);
        return savedTheater;


    }

}