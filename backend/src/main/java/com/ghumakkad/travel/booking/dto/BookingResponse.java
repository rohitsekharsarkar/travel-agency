package com.ghumakkad.travel.booking.dto;

import com.ghumakkad.travel.booking.Booking;
import com.ghumakkad.travel.booking.BookingStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record BookingResponse(
        Long id,
        Long destinationId,
        String destinationName,
        LocalDate startDate,
        LocalDate endDate,
        long nights,
        int travellers,
        BigDecimal totalAmount,
        BookingStatus status,
        Instant createdAt) {

    public static BookingResponse from(Booking b) {
        return new BookingResponse(
                b.getId(),
                b.getDestinationId(),
                b.getDestinationName(),
                b.getStartDate(),
                b.getEndDate(),
                ChronoUnit.DAYS.between(b.getStartDate(), b.getEndDate()),
                b.getTravellers(),
                b.getTotalAmount(),
                b.getStatus(),
                b.getCreatedAt());
    }
}
