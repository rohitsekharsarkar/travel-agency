package com.ghumakkad.travel.destination;

import java.math.BigDecimal;

/**
 * The small, stable view of a destination that other modules (like Booking) may use.
 * This is the Destination module's "contract": if Destination becomes its own service,
 * this is what its HTTP endpoint would return.
 */
public record DestinationSummary(Long id, String name, String slug, BigDecimal pricePerNight) {

    static DestinationSummary from(Destination d) {
        return new DestinationSummary(d.getId(), d.getName(), d.getSlug(), d.getPricePerNight());
    }
}
