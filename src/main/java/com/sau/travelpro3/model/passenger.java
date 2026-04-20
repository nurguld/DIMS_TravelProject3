package com.sau.travelpro3.model;


import com.sau.travelpro3.dtos.PassengerDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String name;
    @Column
    private String address;
    @Column
    private String telephone;
    @Column
    private String imageUrl = "nophoto.jpg";


    @OneToMany(mappedBy = "passenger", cascade = CascadeType.ALL)
    private List<travel> travels;

    public passenger(PassengerDTO PassengerDTO) {
        this.id = PassengerDTO.getId();
        this.name = PassengerDTO.getName();
        this.address = PassengerDTO.getAddress();
        this.telephone = PassengerDTO.getTelephone();
        if(PassengerDTO.getImageUrl() != null) {
            this.imageUrl = PassengerDTO.getImageUrl();
        }
    }

    public PassengerDTO viewAsPassengerDTO() {
        return new PassengerDTO(id, name, address, telephone, imageUrl);
    }
}