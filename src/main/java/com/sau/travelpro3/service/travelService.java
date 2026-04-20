package com.sau.travelpro3.service;

import com.sau.travelpro3.dtos.TravelDTO;
import com.sau.travelpro3.model.travel;

import java.util.List;

public interface travelService {
    public List<TravelDTO> getAllTravel();
    public TravelDTO getTravelById(Long id);
    public TravelDTO createTravel(travel travel);
    public TravelDTO updateTravel(Long id, travel travel);
    public void deleteTravel(Long id);
}