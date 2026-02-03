package com.example.Medikart.model;

import lombok.Data;


import java.time.DayOfWeek;
import java.time.LocalDateTime;

@Data
public class TimeSlot {

    private String id;
    private DayOfWeek dayOfWeek;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean available;
}
