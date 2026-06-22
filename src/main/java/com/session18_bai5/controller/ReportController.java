package com.session18_bai5.controller;

import com.session18_bai5.dto.RevenueResponse;
import com.session18_bai5.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/revenue")
    public ResponseEntity<RevenueResponse> getRevenue(@RequestParam String type) {
        RevenueResponse response = reportService.getRevenue(type);
        return ResponseEntity.ok(response);
    }
}
