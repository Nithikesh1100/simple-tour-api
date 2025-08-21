package com.example.simple_tour_api.controller;

import com.example.simple_tour_api.dto.TourPackageRequest;
import com.example.simple_tour_api.dto.TourPackageResponse;
import com.example.simple_tour_api.service.TourService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
@RequiredArgsConstructor
public class TourController {

    private final TourService tourService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TourPackageResponse create(@Valid @RequestBody TourPackageRequest request) {
        return tourService.create(request);
    }

    @GetMapping
    public List<TourPackageResponse> findAll() {
        return tourService.findAll();
    }

    @GetMapping("/{id}")
    public TourPackageResponse findById(@PathVariable Long id) {
        return tourService.findById(id);
    }
}
