package com.session18_bai5.config;

import com.session18_bai5.entity.*;
import com.session18_bai5.repository.OrderRepository;
import com.session18_bai5.repository.ProductRepository;
import com.session18_bai5.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository,
                                       ProductRepository productRepository,
                                       OrderRepository orderRepository,
                                       PasswordEncoder passwordEncoder) {
        return args -> {
            User customer = new User("customer", passwordEncoder.encode("123456"), Role.CUSTOMER);
            User admin = new User("admin", passwordEncoder.encode("123456"), Role.ADMIN);
            userRepository.saveAll(List.of(customer, admin));

            Product p1 = new Product("Laptop", 15000000.0);
            Product p2 = new Product("Phone", 8000000.0);
            productRepository.saveAll(List.of(p1, p2));

            Order order = new Order();
            order.setUser(customer);
            order.setOrderDate(LocalDateTime.now());
            order.setTotalAmount(15000000.0);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(p1);
            item.setQuantity(1);
            item.setPrice(15000000.0);

            order.setOrderItems(List.of(item));
            orderRepository.save(order);
        };
    }
}
