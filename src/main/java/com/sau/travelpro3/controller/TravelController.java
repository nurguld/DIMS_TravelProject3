package com.sau.travelpro3.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sau.travelpro3.dtos.BusDTO;
import com.sau.travelpro3.dtos.PassengerDTO;
import com.sau.travelpro3.dtos.TravelDTO;
import com.sau.travelpro3.service.busService;
import com.sau.travelpro3.service.passengerService;
import com.sau.travelpro3.service.travelService;
import com.sau.travelpro3.model.bus;
import com.sau.travelpro3.model.passenger;
import com.sau.travelpro3.model.travel;
import com.sau.travelpro3.repository.busRepository;
import com.sau.travelpro3.repository.passengerRepository;

@Controller
@RequestMapping("/travel")
public class TravelController {

    private final travelService travelService;
    private final busService busService;
    private final passengerService passengerService;
    private final busRepository busRepository;
    private final passengerRepository passengerRepository;

    public TravelController(busService busService,
        passengerService passengerService,
        travelService travelService,
        busRepository busRepository,
        passengerRepository passengerRepository){
        this.busService = busService;
        this.passengerService = passengerService;
        this.travelService = travelService;
        this.busRepository = busRepository;
        this.passengerRepository = passengerRepository;
    }

    @GetMapping("/all")
    public String getAllTravels(Model model){
        List<TravelDTO> travels = travelService.getAllTravel();
        model.addAttribute("travels", travels);
        return "travel/all";
    }

    @GetMapping(value="/{id}")
    public String getTravel(@PathVariable Long id, Model model){
        if(id == null || id == 0) return "redirect:/travel/all";
        model.addAttribute("travel", travelService.getTravelById(id));
        return "travel/_show";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addTravel(Model model) {
        model.addAttribute("travel", new TravelDTO());
        model.addAttribute("passengers", passengerService.getAllPassengers());
        model.addAttribute("buses", busService.getAllBusses());
        return "travel/_add";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String travelAdd(@ModelAttribute("travel") TravelDTO travelDTO,
                            @RequestParam("passengerId") Long passengerId,
                            @RequestParam("busId") Long busId) {
        travel travel = new travel(travelDTO);
        bus bus = busRepository.findById(busId).orElse(null);
        passenger passenger = passengerRepository.findById(passengerId).orElse(null);
        travel.setPassenger(passenger);
        travel.setBus(bus);
        travelService.createTravel(travel);
        return "redirect:/travel/all";
    }

    @GetMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateTrvaelForm(@PathVariable Long id, Model model) {
        model.addAttribute("travel", travelService.getTravelById(id));
        model.addAttribute("buses", busService.getAllBusses());
        model.addAttribute("passengers", passengerService.getAllPassengers());
        return "travel/_update";
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateTrvael(@ModelAttribute("travel") TravelDTO travelDTO,
                               @RequestParam("passengerId") Long passengerId,
                               @RequestParam("busId") Long busId) {
        travel travel = new travel(travelDTO);
        bus bus = busRepository.findById(busId).orElse(null);
        passenger passenger = passengerRepository.findById(passengerId).orElse(null);
        travel.setBus(bus);
        travel.setPassenger(passenger);
        travelService.updateTravel(travelDTO.getId(), travel);
        return "redirect:/travel/all";
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTravel(@PathVariable Long id){
        if(id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        travelService.deleteTravel(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
