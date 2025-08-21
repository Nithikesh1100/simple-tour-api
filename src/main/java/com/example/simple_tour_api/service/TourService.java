package com.example.simple_tour_api.service;

import com.example.simple_tour_api.dto.TourPackageRequest;
import com.example.simple_tour_api.dto.TourPackageResponse;

import java.util.List;

public interface TourService {


    TourPackageResponse create(TourPackageRequest request);
    List<TourPackageResponse> findAll();
    TourPackageResponse findById(Long id);
}
