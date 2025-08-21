package com.example.simple_tour_api.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="tour_packages")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TourPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String image;

    @Column(nullable = false)
    private String discountInPercentage;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private String duration;

    @Column(nullable = false)
    private String actualPrice;

    @Column(nullable = false)
    private String discountedPrice;
}
