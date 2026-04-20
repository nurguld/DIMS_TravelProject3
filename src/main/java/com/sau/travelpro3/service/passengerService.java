package com.sau.travelpro3.service;
import com.sau.travelpro3.dtos.PassengerDTO;

import java.util.List;

public interface passengerService {
    public List<PassengerDTO> getAllPassengers();
    public PassengerDTO getPassengerById(Long id);
    public PassengerDTO addPassenger(PassengerDTO passenger);
    public PassengerDTO updatePassenger(Long id, PassengerDTO passenger);
    public void deletePassenger(Long id);
}
