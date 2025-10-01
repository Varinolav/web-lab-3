package ru.varino.models;


import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Entity
@Named("pointBean")
@SessionScoped
@Table(name = "points")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Point implements Serializable {
    @Id()
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    private int id;

    @Column(nullable = false)
    private BigDecimal x;

    @Column(nullable = false)
    private BigDecimal y;

    @Column(nullable = false)
    private BigDecimal r;

    @Column(nullable = false)
    private LocalDateTime time;

    @Column(nullable = false)
    private boolean hit;

    public String getFormattedTime() {
        return time.plusHours(3).format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"));
    }
}