package com.ghumakkad.travel.destination.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Body for creating or updating a destination. Slug is optional; it's generated from the name if missing. */
public record DestinationRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 140) @Pattern(regexp = "^[a-z0-9]+(-[a-z0-9]+)*$", message = "use lowercase letters, numbers and hyphens")
        String slug,
        @NotBlank @Size(max = 120) String region,
        @Size(max = 80) String country,
        @NotBlank @Size(max = 280) String shortDescription,
        String description,
        @Size(max = 120) String bestTimeToVisit,
        @Size(max = 500) String imageUrl,
        boolean featured) {
}
