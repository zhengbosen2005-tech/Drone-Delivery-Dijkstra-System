package com.ccs3402.studentregistration.controller;

import com.ccs3402.studentregistration.repository.DeliveryOrderRepository;
import com.ccs3402.studentregistration.repository.LocationRepository;
import com.ccs3402.studentregistration.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private DeliveryOrderRepository deliveryOrderRepository;

    @GetMapping({"/", "/home"})
    public String home(Model model, @RequestParam(value = "denied", required = false) String denied) {
        model.addAttribute("locationCount", locationRepository.count());
        model.addAttribute("routeCount", routeRepository.count());
        model.addAttribute("deliveryCount", deliveryOrderRepository.count());
        if (denied != null) {
            model.addAttribute("accessDenied", true);
        }
        return "home";
    }
}
