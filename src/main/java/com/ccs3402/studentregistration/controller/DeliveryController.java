package com.ccs3402.studentregistration.controller;

import com.ccs3402.studentregistration.entity.DeliveryOrder;
import com.ccs3402.studentregistration.entity.Location;
import com.ccs3402.studentregistration.repository.DeliveryOrderRepository;
import com.ccs3402.studentregistration.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DeliveryController {

    @Autowired
    private DeliveryOrderRepository deliveryOrderRepository;

    @Autowired
    private LocationRepository locationRepository;

    @GetMapping("/deliveries")
    public String getAllDeliveries(Model model) {
        List<Location> locations = locationRepository.findAll();
        Map<Long, String> locationNameMap = new LinkedHashMap<>();
        for (Location location : locations) {
            locationNameMap.put(location.getLocationId(), location.getLocationName());
        }
        model.addAttribute("deliveries", deliveryOrderRepository.findAll());
        model.addAttribute("locationNameMap", locationNameMap);
        return "deliveries";
    }

    @GetMapping("/addDelivery")
    public String addDeliveryPage(Model model) {
        Long nextDeliveryId = deliveryOrderRepository.findAll().stream()
                .map(DeliveryOrder::getDeliveryId)
                .filter(id -> id != null)
                .max(Long::compareTo)
                .orElse(0L) + 1;
        model.addAttribute("nextDeliveryId", nextDeliveryId);
        model.addAttribute("currentDate", LocalDate.now().toString());
        model.addAttribute("locations", locationRepository.findAll());
        return "add-delivery";
    }

    @PostMapping("/saveDelivery")
    public String saveDelivery(DeliveryOrder deliveryOrder) {
        deliveryOrderRepository.save(deliveryOrder);
        return "redirect:/deliveries";
    }

    @GetMapping("/editDelivery/{id}")
    public String editDelivery(@PathVariable Long id, Model model) {
        model.addAttribute("delivery", deliveryOrderRepository.findById(id).orElse(null));
        model.addAttribute("locations", locationRepository.findAll());
        return "edit-delivery";
    }

    @PostMapping("/updateDelivery")
    public String updateDelivery(DeliveryOrder deliveryOrder) {
        deliveryOrderRepository.save(deliveryOrder);
        return "redirect:/deliveries";
    }

    @GetMapping("/deleteDelivery/{id}")
    public String deleteDelivery(@PathVariable Long id) {
        deliveryOrderRepository.deleteById(id);
        return "redirect:/deliveries";
    }
}
