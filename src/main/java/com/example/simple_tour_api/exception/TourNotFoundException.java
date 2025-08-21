package com.example.simple_tour_api.exception;

public class TourNotFoundException extends RuntimeException{
    public TourNotFoundException(String message) { super(message); }
}
