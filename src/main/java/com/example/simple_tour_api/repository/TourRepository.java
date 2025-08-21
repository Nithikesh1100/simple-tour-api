package com.example.simple_tour_api.repository;

import com.example.simple_tour_api.entity.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRepository extends JpaRepository<TourPackage, Long> {

}
