package com.cinema.cinema.repository;

import com.cinema.cinema.dto.TheaterRevenueDTO;
import com.cinema.cinema.model.Booking;
import com.cinema.cinema.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByUser(User user);


    @Query("""
SELECT new com.cinema.cinema.dto.TheaterRevenueDTO(
    t.id,
    t.name,
    COALESCE(SUM(b.totalAmount), 0) 
)
FROM Booking b
JOIN b.show s
JOIN s.theater t
WHERE b.status = 'COMPLETED'
GROUP BY t.id, t.name
""")
    List<TheaterRevenueDTO> getTotalRevenuePerTheater();
}


// Implemented Join
// Need to check for N+1 Problemww