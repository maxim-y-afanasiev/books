package com.example.demo.books.model;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class Renter {
    private String userId;
    int age;
}
