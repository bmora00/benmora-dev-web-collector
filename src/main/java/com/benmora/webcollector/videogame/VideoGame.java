package com.benmora.webcollector.videogame;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;


@Entity
@Table(name = "livetracker_videogame")
public record VideoGame (
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id,
    @Column(name = "title", nullable = false)
    String title,
    @Column(name = "time_consumed", nullable = false)
    Long timeConsumed
    
) {}
