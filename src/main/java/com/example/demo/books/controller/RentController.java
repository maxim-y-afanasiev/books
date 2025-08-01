package com.example.demo.books.controller;

import com.example.demo.books.service.LeaseService;
import com.example.demo.books.service.SecurityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class RentController {
    private final LeaseService leaseService;
    private final SecurityService securityService;

    public RentController(LeaseService leaseService, SecurityService securityService) {
        this.leaseService = leaseService;
        this.securityService = securityService;
    }

    @PostMapping("/rentBook")
    public void rent(String userId, UUID bookId){
        leaseService.rentBook(userId,bookId);
    }
    @PostMapping("/rentForMe")
    public void rentForMe(UUID bookId){
        //... validate input
        leaseService.rentBook(securityService.getCurrentUser(),bookId);
    }
}
