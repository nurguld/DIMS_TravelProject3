package com.sau.travelpro3.service;

import com.sau.travelpro3.dtos.PassengerDTO;
import com.sau.travelpro3.exception.errorMessages;
import com.sau.travelpro3.exception.resourceNotFoundException;
import com.sau.travelpro3.model.passenger;
import com.sau.travelpro3.repository.passengerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class passengerServicelmpl implements passengerService {
    private final passengerRepository passengerRepository;

    public passengerServicelmpl(passengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public PassengerDTO getPassengerById(Long id) {
        return passengerRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_PASSENGER_NOT_FOUND + ": " + id)).viewAsPassengerDTO();
    }

    public List<PassengerDTO> getAllPassengers() {
        return passengerRepository.findAll().stream().map(passenger::viewAsPassengerDTO).toList();
    }

    public PassengerDTO addPassenger(PassengerDTO passengerDTO) {
        passenger passenger = new passenger(passengerDTO);
        passenger.setId(null);
        return passengerRepository
                .save(passenger)
                .viewAsPassengerDTO();
    }

    public PassengerDTO updatePassenger(Long id, PassengerDTO passengerDTO) {
        passengerRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_PASSENGER_NOT_FOUND + ": " + id));
        passenger passenger = new passenger(passengerDTO);
        passenger.setId(id);
        return passengerRepository.save(passenger).viewAsPassengerDTO();
    }

    public void deletePassenger(Long id) {
        passengerRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_PASSENGER_NOT_FOUND + ": " + id));
        passengerRepository.deleteById(id);
    }

}
