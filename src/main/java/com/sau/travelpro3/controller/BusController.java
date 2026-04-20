package com.sau.travelpro3.controller;
import java.util.List;

import com.sau.travelpro3.dtos.BusDTO;
import com.sau.travelpro3.service.busService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
@RequestMapping("/bus")
public class BusController {

    private final busService busService;

    public BusController(busService busService){
        this.busService = busService;
    }

    @GetMapping("/all")
    public String getAllBusses(Model model){
        List<BusDTO> buses = busService.getAllBusses();
        model.addAttribute("buses", buses);
        return "bus/all";
    }

    @GetMapping(value="/{id}")
    public String getBus(@PathVariable Long id, Model model){
        if(id == null || id == 0) return "redirect:/bus/all";
        model.addAttribute("bus", busService.getBusById(id));
        return "bus/_show";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addBus(Model model) {
        model.addAttribute("bus", new BusDTO());
        return "bus/_add";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String createBus(@ModelAttribute("bus") BusDTO bus) {
        busService.createBus(bus);
        return "redirect:/bus/all";
    }

    @GetMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateBusForm(@PathVariable Long id, Model model) {
        model.addAttribute("bus", busService.getBusById(id));
        return "bus/_update";
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateBus(@ModelAttribute("bus") BusDTO bus) {
        busService.updateBus(bus.getId(), bus);
        return "redirect:/bus/all";
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBus(@PathVariable Long id){
        if(id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        busService.deleteBus(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
