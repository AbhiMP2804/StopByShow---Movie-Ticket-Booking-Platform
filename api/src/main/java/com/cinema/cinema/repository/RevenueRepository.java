package com.cinema.cinema.repository;

import com.cinema.cinema.model.Theater_Revenue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevenueRepository extends JpaRepository<Theater_Revenue,Long> {
}
