package com.cinema.cinema.model;

import com.cinema.cinema.model.type.Status_type;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "theater_revenue")
public class Theater_Revenue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "theater_id", nullable = false)
    private Theater theater;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false, updatable = false)
    private BigDecimal amount;


    @Column(nullable = false, updatable = false)
    @Enumerated(EnumType.STRING)
    private Status_type status_type;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
