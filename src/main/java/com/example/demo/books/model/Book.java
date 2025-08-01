package com.example.demo.books.model;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class Book {
    private     UUID id;
    private String title;
    private boolean leased;
    private int minimumAge;
}
