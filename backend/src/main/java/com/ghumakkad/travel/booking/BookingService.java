package com.ghumakkad.travel.booking;

import com.ghumakkad.travel.booking.dto.BookingResponse;
import com.ghumakkad.travel.booking.dto.CreateBookingRequest;
import com.ghumakkad.travel.common.ResourceNotFoundException;
import com.ghumakkad.travel.destination.DestinationService;
import com.ghumakkad.travel.destination.DestinationSummary;
import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookings;
    private final DestinationService destinations;

    public BookingService(BookingRepository bookings, DestinationService destinations) {
        this.bookings = bookings;
        this.destinations = destinations;
    }

    @Transactional
    public BookingResponse create(Long userId, CreateBookingRequest request) {
        // Ask the Destination module, through its public method. Throws 404 if it doesn't exist.
        DestinationSummary destination = destinations.getSummary(request.destinationId());

        // The server works out the price. Never trust a price sent by the browser.
        long nights = ChronoUnit.DAYS.between(request.startDate(), request.endDate());
        BigDecimal total = destination.pricePerNight()
                .multiply(BigDecimal.valueOf(nights))
                .multiply(BigDecimal.valueOf(request.travellers()));

        Booking booking = new Booking(
                userId,
                destination.id(),
                destination.name(),
                request.startDate(),
                request.endDate(),
                request.travellers(),
                total);
        return BookingResponse.from(bookings.save(booking));
    }

    public List<BookingResponse> listForUser(Long userId) {
        return bookings.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(BookingResponse::from)
                .toList();
    }

    public BookingResponse getForUser(Long userId, Long bookingId) {
        return bookings.findByIdAndUserId(bookingId, userId)
                .map(BookingResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("No booking with id " + bookingId));
    }
}
