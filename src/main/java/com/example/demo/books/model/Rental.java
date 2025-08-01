package com.example.demo.books.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.UUID;

@Builder
@Getter
public class Rental {
    private String userId;
    private UUID bookId;
}
