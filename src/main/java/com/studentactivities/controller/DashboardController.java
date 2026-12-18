package com.studentactivities.controller;

import com.studentactivities.dto.DashboardSummary;
import com.studentactivities.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    /** Returns all dashboard cards, chart data, recent records and quick links. */
    @GetMapping
    public DashboardSummary getDashboard() {
        return dashboardService.getSummary();
    }

    /** Simple health endpoint for manual verification. */
    @GetMapping("/health")
    public String health() {
        return "Dashboard API is running";
    }
}
