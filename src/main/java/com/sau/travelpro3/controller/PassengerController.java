package com.sau.travelpro3.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.util.StringUtils;

import com.sau.travelpro3.dtos.PassengerDTO;
import com.sau.travelpro3.service.passengerService;

@Controller
@RequestMapping("/passenger")
public class PassengerController {

    private final passengerService passengerService;
    private final String UPLOAD_DIR = "src/main/resources/static/images/";
    private static final String DEFAULT_IMAGE = "nophoto.jpg";

    public PassengerController(passengerService passengerService){
        this.passengerService = passengerService;
    }

    @GetMapping("/all")
    public String getAllPassenger(Model model){
        List<PassengerDTO> passengers = passengerService.getAllPassengers();
        model.addAttribute("passengers", passengers);
        return "passenger/all";
    }

    @GetMapping(value="/{id}")
    public String getAllPassengers(@PathVariable Long id, Model model){
        if(id == null || id == 0) return "redirect:/passenger/all";
        model.addAttribute("passenger", passengerService.getPassengerById(id));
        return "passenger/_show";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String createPassenger(Model model) {
        model.addAttribute("passenger", new PassengerDTO());
        return "passenger/_add";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String createPassenger(@ModelAttribute("passenger") PassengerDTO passenger,
                                  @RequestParam("file") MultipartFile file) {
        if (file != null && !file.isEmpty()) {
            try {
                passenger.setImageUrl(storeImage(file));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            passenger.setImageUrl(DEFAULT_IMAGE);
        }

        passengerService.addPassenger(passenger);
        return "redirect:/passenger/all";
    }

    @GetMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updatePassengerForm(@PathVariable Long id, Model model) {
        model.addAttribute("passenger", passengerService.getPassengerById(id));
        return "passenger/_update";
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updatePassenger(@ModelAttribute("passenger") PassengerDTO passenger,
                                  @RequestParam(value = "file", required = false) MultipartFile file) {
        PassengerDTO existing = passengerService.getPassengerById(passenger.getId());

        if (file != null && !file.isEmpty()) {
            try {
                passenger.setImageUrl(storeImage(file));
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            passenger.setImageUrl(existing.getImageUrl() == null || existing.getImageUrl().isBlank()
                    ? DEFAULT_IMAGE
                    : existing.getImageUrl());
        }

        passengerService.updatePassenger(passenger.getId(), passenger);
        return "redirect:/passenger/all";
    }

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBus(@PathVariable Long id){
        if(id == null || id == 0) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        passengerService.deletePassenger(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    private String storeImage(MultipartFile file) throws IOException {
        String fileName = normalizeFileName(file.getOriginalFilename());
        String uniqueFileName = System.currentTimeMillis() + "_" + fileName;
        Path path = Paths.get(UPLOAD_DIR);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
        Path filePath = path.resolve(uniqueFileName);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        return uniqueFileName;
    }

    private String normalizeFileName(String originalFileName) {
        String cleaned = StringUtils.cleanPath(originalFileName == null ? "image" : originalFileName).trim();
        String normalized = Normalizer.normalize(cleaned, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("[^a-zA-Z0-9._-]", "_")
                .toLowerCase(Locale.ROOT);
        return normalized.isBlank() ? "image" : normalized;
    }
}
