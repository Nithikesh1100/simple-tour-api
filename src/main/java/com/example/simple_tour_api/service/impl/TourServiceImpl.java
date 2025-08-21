package com.example.simple_tour_api.service.impl;

import com.example.simple_tour_api.dto.TourPackageRequest;
import com.example.simple_tour_api.dto.TourPackageResponse;
import com.example.simple_tour_api.entity.TourPackage; // Adjust package as needed
import com.example.simple_tour_api.exception.TourNotFoundException;
import com.example.simple_tour_api.repository.TourRepository;
import com.example.simple_tour_api.service.TourService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TourServiceImpl implements TourService {

    private final TourRepository repo;

    private TourPackageResponse map(TourPackage t) {
        return TourPackageResponse.builder()
                .id(t.getId())
                .image(t.getImage())
                .discountInPercentage(t.getDiscountInPercentage())
                .title(t.getTitle())
                .description(t.getDescription())
                .duration(t.getDuration())
                .actualPrice(t.getActualPrice())
                .discountedPrice(t.getDiscountedPrice())
                .build();
    }

    @Override
    public TourPackageResponse create(TourPackageRequest r) {
        // Input validation
        if (r == null) {
            throw new IllegalArgumentException("TourPackageRequest cannot be null");
        }

        TourPackage entity = TourPackage.builder()
                // Don't set ID for create - let database generate it
                // .id(r.getId()) // Remove this line
                .image(r.getImage())
                .discountInPercentage(r.getDiscountInPercentage())
                .title(r.getTitle())
                .description(r.getDescription())
                .duration(r.getDuration())
                .actualPrice(r.getActualPrice())
                .discountedPrice(r.getDiscountedPrice())
                .build();

        return map(repo.save(entity));
    }

    @Override
    public List<TourPackageResponse> findAll() {
        return repo.findAll().stream()
                .map(this::map)
                .toList();
    }

    @Override
    public TourPackageResponse findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }

        return repo.findById(id)
                .map(this::map)
                .orElseThrow(() -> new TourNotFoundException("Tour with id " + id + " not found"));
    }
}