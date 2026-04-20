package com.sau.travelpro3.service;

import com.sau.travelpro3.dtos.BusDTO;
import java.util.List;

public interface busService {
    List<BusDTO> getAllBusses();
    BusDTO getBusById(Long id);
    void deleteBus(Long id);
    BusDTO createBus(BusDTO busDto);
    BusDTO updateBus(Long id, BusDTO busDto);
}