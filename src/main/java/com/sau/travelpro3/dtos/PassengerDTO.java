package com.sau.travelpro3.dtos;

import java.util.List;

import com.sau.travelpro3.dtos.TravelDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDTO {
    private Long id;
    private String name;
    private String address;
    private String telephone;
    private String imageUrl = "nophoto.jpg";
    private List<TravelDTO> travels;

    public PassengerDTO(Long id, String name, String address, String telephone, String imageUrl) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.telephone = telephone;
        this.imageUrl = imageUrl;
    }


}