package com.sau.travelpro3.dtos;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusDTO {
    private Long id;
    private String agency;
    private String origin;
    private String destination;
    private List<TravelDTO> travel;

    public BusDTO(Long id, String agency, String origin, String destination) {
        this.id = id;
        this.agency = agency;
        this.origin = origin;
        this.destination = destination;

    }
}