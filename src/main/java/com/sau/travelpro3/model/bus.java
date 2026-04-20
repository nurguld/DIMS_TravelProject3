package com.sau.travelpro3.model;

import com.sau.travelpro3.dtos.BusDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 16)
    private String agency;

    @Column(length = 16)
    private String origin;

    @Column(length = 16)
    private String destination;

    @OneToMany(mappedBy = "bus", cascade = CascadeType.ALL)
    private List<travel> travels;

    public bus(BusDTO busDTO) {

        this.agency = busDTO.getAgency();
        this.origin = busDTO.getOrigin();
        this.destination = busDTO.getDestination();
    }

    public BusDTO viewAsBusDTO() {
        return new BusDTO(id, agency, origin, destination);
    }
}