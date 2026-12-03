package com.ghumakkad.travel.booking;

import com.ghumakkad.travel.auth.AuthUser;
import com.ghumakkad.travel.booking.dto.BookingResponse;
import com.ghumakkad.travel.booking.dto.CreateBookingRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Every endpoint here needs a logged-in user (see SecurityConfig). */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse create(@AuthenticationPrincipal AuthUser user,
                                  @Valid @RequestBody CreateBookingRequest request) {
        return service.create(user.id(), request);
    }

    @GetMapping
    public List<BookingResponse> mine(@AuthenticationPrincipal AuthUser user) {
        return service.listForUser(user.id());
    }

    @GetMapping("/{id}")
    public BookingResponse get(@AuthenticationPrincipal AuthUser user, @PathVariable Long id) {
        return service.getForUser(user.id(), id);
    }
}
