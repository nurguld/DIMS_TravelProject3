package com.sau.travelpro3.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravelDTO {
    private long id;
    private LocalDate date;
    private LocalTime time;
    private String price;
    private String seat;
    private PassengerDTO passengerDTO;
    private BusDTO busDTO;

    public TravelDTO(long id, LocalDate date, LocalTime time, String price, String seat) {
        this.id = id;
        this.date = date;
        this.time = time;
        this.price = price;
        this.seat = seat;
    }
}