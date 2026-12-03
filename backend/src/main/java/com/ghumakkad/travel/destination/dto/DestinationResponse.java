package com.ghumakkad.travel.destination.dto;

import com.ghumakkad.travel.destination.Destination;

public record DestinationResponse(
        Long id,
        String name,
        String slug,
        String region,
        String country,
        String shortDescription,
        String description,
        String bestTimeToVisit,
        String imageUrl,
        boolean featured) {

    public static DestinationResponse from(Destination d) {
        return new DestinationResponse(d.getId(), d.getName(), d.getSlug(), d.getRegion(), d.getCountry(),
                d.getShortDescription(), d.getDescription(), d.getBestTimeToVisit(), d.getImageUrl(), d.isFeatured());
    }
}
