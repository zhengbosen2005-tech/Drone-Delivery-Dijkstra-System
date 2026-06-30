package com.ccs3402.studentregistration.controller;

import com.ccs3402.studentregistration.repository.LocationRepository;
import com.ccs3402.studentregistration.repository.RouteRepository;
import com.ccs3402.studentregistration.service.DijkstraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PlannerController {

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private DijkstraService dijkstraService;

    @GetMapping("/planner")
    public String plannerPage(Model model) {
        model.addAttribute("locations", locationRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());
        return "planner";
    }

    @PostMapping("/calculatePath")
    public String calculatePath(@RequestParam Long startLocationId,
                                @RequestParam Long destinationLocationId,
                                Model model) {
        DijkstraService.PathResult result = dijkstraService.findShortestPath(
                locationRepository.findAll(),
                routeRepository.findAll(),
                startLocationId,
                destinationLocationId
        );

        model.addAttribute("locations", locationRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());
        model.addAttribute("result", result);
        model.addAttribute("selectedStart", startLocationId);
        model.addAttribute("selectedDestination", destinationLocationId);
        return "planner";
    }
}
