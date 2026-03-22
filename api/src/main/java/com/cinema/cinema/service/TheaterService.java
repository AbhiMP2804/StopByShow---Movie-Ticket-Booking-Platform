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

         Theater new_thearer = theaterRepository.save(theater);
         createSeatsForTheater(new_thearer); // to create seats for each theater
         return new_thearer;

    }

    //To create seats for each new theater
    public void createSeatsForTheater(Theater theater) {
        List<Seat> seats = new ArrayList<>();

        String[] rows = {"A", "B", "C"};
        int seatsPerRow = 8;

        for (String row : rows) {
            for (int i = 1; i <= seatsPerRow; i++) {
                Seat seat = new Seat();
                seat.setTheaterId(theater.getId()); // current design
                seat.setRowNumber(row);
                seat.setSeatNumber(String.valueOf(i));

                seats.add(seat);
            }
        }

        seatRepository.saveAll(seats);
    }

}