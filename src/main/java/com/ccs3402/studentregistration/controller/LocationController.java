package com.ccs3402.studentregistration.controller;

import com.ccs3402.studentregistration.entity.Location;
import com.ccs3402.studentregistration.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LocationController {

    @Autowired
    private LocationRepository locationRepository;

    @GetMapping("/locations")
    public String getAllLocations(Model model) {
        model.addAttribute("locations", locationRepository.findAll());
        return "locations";
    }

    @GetMapping("/addLocation")
    public String addLocationPage(Model model) {
        Long nextLocationId = locationRepository.findAll().stream()
                .map(Location::getLocationId)
                .filter(id -> id != null)
                .max(Long::compareTo)
                .orElse(0L) + 1;
        model.addAttribute("nextLocationId", nextLocationId);
        return "add-location";
    }

    @PostMapping("/saveLocation")
    public String saveLocation(Location location) {
        locationRepository.save(location);
        return "redirect:/locations";
    }

    @GetMapping("/editLocation/{id}")
    public String editLocation(@PathVariable Long id, Model model) {
        model.addAttribute("location", locationRepository.findById(id).orElse(null));
        return "edit-location";
    }

    @PostMapping("/updateLocation")
    public String updateLocation(Location location) {
        locationRepository.save(location);
        return "redirect:/locations";
    }

    @GetMapping("/deleteLocation/{id}")
    public String deleteLocation(@PathVariable Long id) {
        locationRepository.deleteById(id);
        return "redirect:/locations";
    }
}
