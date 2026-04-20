package com.sau.travelpro3.service;


import com.sau.travelpro3.dtos.BusDTO;
import com.sau.travelpro3.dtos.PassengerDTO;
import com.sau.travelpro3.dtos.TravelDTO;
import com.sau.travelpro3.exception.errorMessages;
import com.sau.travelpro3.exception.resourceAlreadyExistsException;
import com.sau.travelpro3.exception.resourceNotFoundException;
import com.sau.travelpro3.model.travel;
import com.sau.travelpro3.repository.busRepository;
import com.sau.travelpro3.repository.passengerRepository;
import com.sau.travelpro3.repository.travelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class travelServiceImpl implements travelService {
    private final travelRepository travelRepository;
    private final passengerRepository passengerRepository;
    private final busRepository busRepository;

    public travelServiceImpl(travelRepository travelRepository, passengerRepository passengerRepository, busRepository busRepository) {
        this.travelRepository = travelRepository;
        this.passengerRepository = passengerRepository;
        this.busRepository = busRepository;
    }

    private TravelDTO mapTravel(travel t) {
        TravelDTO travelDTO = new TravelDTO(t.getId(), t.getDate(), t.getTime(), t.getPrice(), t.getSeat());

        if (t.getPassenger() != null) {
            PassengerDTO passengerDTO = new PassengerDTO(
                    t.getPassenger().getId(),
                    t.getPassenger().getName(),
                    t.getPassenger().getAddress(),
                    t.getPassenger().getTelephone(),
                    t.getPassenger().getImageUrl()
            );
            travelDTO.setPassengerDTO(passengerDTO);
        }

        if (t.getBus() != null) {
            BusDTO busDTO = new BusDTO(
                    t.getBus().getId(),
                    t.getBus().getAgency(),
                    t.getBus().getOrigin(),
                    t.getBus().getDestination()
            );
            travelDTO.setBusDTO(busDTO);
        }

        return travelDTO;
    }

    public TravelDTO getTravelById(Long id) {
        travel t = travelRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_TRAVEL_NOT_FOUND + ": " + id));
        return mapTravel(t);
    }
    public List<TravelDTO> getAllTravel() {
        return travelRepository.findAll().stream().map(this::mapTravel).toList();
    }
    public TravelDTO createTravel(travel travel) {
        if (travelRepository.findById(travel.getId()).isPresent()) {
            throw new resourceAlreadyExistsException(errorMessages.ERROR_TRAVEL_ALREADY_EXIST + ": " + travel.getId());
        }
        return travelRepository.save(travel).viewAsTravelDTO();
    }
    public TravelDTO updateTravel(Long id, travel travel) {
        travelRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_TRAVEL_NOT_FOUND + ": " + id));
        travel.setId(id);
        return travelRepository.save(travel).viewAsTravelDTO();
    }
    public void deleteTravel(Long id) {
        travelRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_TRAVEL_NOT_FOUND + ": " + id));
        travelRepository.deleteById(id);
    }
}
