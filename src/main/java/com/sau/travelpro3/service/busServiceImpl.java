package com.sau.travelpro3.service;

import com.sau.travelpro3.dtos.BusDTO;
import com.sau.travelpro3.exception.errorMessages;
import com.sau.travelpro3.exception.resourceNotFoundException;
import com.sau.travelpro3.model.bus;
import com.sau.travelpro3.repository.busRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class busServiceImpl implements busService {
    private final busRepository busRepository;

    public busServiceImpl(busRepository busRepository) {
        this.busRepository = busRepository;
    }

    @Override
    public List<BusDTO> getAllBusses() {
        return busRepository.findAll().stream()
                .map(bus::viewAsBusDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BusDTO createBus(BusDTO busDto) {
        bus newBus = new bus(busDto);
        return busRepository.save(newBus).viewAsBusDTO();
    }

    @Override
    public BusDTO updateBus(Long id, BusDTO busDto) {
        bus existingBus = busRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_BUS_NOT_FOUND + ": " + id));

        existingBus.setAgency(busDto.getAgency());
        existingBus.setOrigin(busDto.getOrigin());
        existingBus.setDestination(busDto.getDestination());

        return busRepository.save(existingBus).viewAsBusDTO();
    }

    @Override
    public BusDTO getBusById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new resourceNotFoundException(errorMessages.ERROR_BUS_NOT_FOUND + ": " + id))
                .viewAsBusDTO();
    }

    @Override
    public void deleteBus(Long id) {
        if (!busRepository.existsById(id)) {
            throw new resourceNotFoundException(errorMessages.ERROR_BUS_NOT_FOUND + ": " + id);
        }
        busRepository.deleteById(id);
    }
}