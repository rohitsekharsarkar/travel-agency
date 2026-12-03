package com.ghumakkad.travel.booking.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record CreateBookingRequest(
        @NotNull Long destinationId,
        @NotNull @FutureOrPresent LocalDate startDate,
        @NotNull LocalDate endDate,
        @NotNull @Min(1) @Max(10) Integer travellers) {

    @AssertTrue(message = "End date must be after the start date, and a trip can be at most 30 nights")
    public boolean isValidDateRange() {
        if (startDate == null || endDate == null) {
            return true; // @NotNull reports missing dates
        }
        long nights = ChronoUnit.DAYS.between(startDate, endDate);
        return nights >= 1 && nights <= 30;
    }
}
