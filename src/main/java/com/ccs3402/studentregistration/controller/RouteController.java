package com.ccs3402.studentregistration.controller;

import com.ccs3402.studentregistration.entity.Location;
import com.ccs3402.studentregistration.entity.Route;
import com.ccs3402.studentregistration.repository.LocationRepository;
import com.ccs3402.studentregistration.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class RouteController {

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private LocationRepository locationRepository;

    @GetMapping("/routes")
    public String getAllRoutes(Model model) {
        List<Location> locations = locationRepository.findAll();
        Map<Long, String> locationNameMap = buildLocationNameMap(locations);
        model.addAttribute("routes", routeRepository.findAll());
        model.addAttribute("locationNameMap", locationNameMap);
        return "routes";
    }

    @GetMapping("/addRoute")
    public String addRoutePage(Model model) {
        Long nextRouteId = routeRepository.findAll().stream()
                .map(Route::getRouteId)
                .filter(id -> id != null)
                .max(Long::compareTo)
                .orElse(0L) + 1;
        model.addAttribute("nextRouteId", nextRouteId);
        model.addAttribute("locations", locationRepository.findAll());
        return "add-route";
    }

    @PostMapping("/saveRoute")
    public String saveRoute(Route route) {
        routeRepository.save(route);
        return "redirect:/routes";
    }

    @GetMapping("/editRoute/{id}")
    public String editRoute(@PathVariable Long id, Model model) {
        model.addAttribute("route", routeRepository.findById(id).orElse(null));
        model.addAttribute("locations", locationRepository.findAll());
        return "edit-route";
    }

    @PostMapping("/updateRoute")
    public String updateRoute(Route route) {
        routeRepository.save(route);
        return "redirect:/routes";
    }

    @GetMapping("/deleteRoute/{id}")
    public String deleteRoute(@PathVariable Long id) {
        routeRepository.deleteById(id);
        return "redirect:/routes";
    }

    private Map<Long, String> buildLocationNameMap(List<Location> locations) {
        Map<Long, String> map = new LinkedHashMap<>();
        for (Location location : locations) {
            map.put(location.getLocationId(), location.getLocationName());
        }
        return map;
    }
}
