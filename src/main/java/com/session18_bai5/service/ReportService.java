package com.session18_bai5.service;

import com.session18_bai5.dto.RevenueResponse;
import com.session18_bai5.entity.Order;
import com.session18_bai5.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ReportService {

    private final OrderRepository orderRepository;

    public ReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public RevenueResponse getRevenue(String type) {
        LocalDateTime start;
        LocalDateTime end = LocalDateTime.now();

        switch (type.toLowerCase()) {
            case "day":
                start = LocalDate.now().atStartOfDay();
                break;
            case "month":
                start = LocalDate.now().withDayOfMonth(1).atStartOfDay();
                break;
            case "year":
                start = LocalDate.now().withDayOfYear(1).atStartOfDay();
                break;
            default:
                throw new RuntimeException("Invalid type. Use: day, month, year");
        }

        List<Order> orders = orderRepository.findByOrderDateBetween(start, end);

        Double totalRevenue = orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();

        return new RevenueResponse(type, totalRevenue, (long) orders.size());
    }
}
