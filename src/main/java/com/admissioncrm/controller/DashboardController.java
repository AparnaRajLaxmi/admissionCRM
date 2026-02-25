package com.admissioncrm.controller;

import org.springframework.web.bind.annotation.*;
import com.admissioncrm.dto.DashboardResponse;
import com.admissioncrm.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public DashboardResponse getDashboard() {
        return dashboardService.getDashboard();
    }
}