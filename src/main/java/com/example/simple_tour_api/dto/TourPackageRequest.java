package com.example.simple_tour_api.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TourPackageRequest {
    @NotNull(message = "id is required")
    @Positive(message = "id must be positive")
    private Long id;

    @NotBlank @URL
    private String image;

    @NotBlank
    @Pattern(regexp = "^[0-9]{1,2}%$", message = "Discount must be like 10%")
    private String discountInPercentage;

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotBlank
    private String duration;

    @NotBlank
    private String actualPrice;

    @NotBlank
    private String discountedPrice;
}
