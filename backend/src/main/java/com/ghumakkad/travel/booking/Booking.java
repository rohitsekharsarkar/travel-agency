package com.ghumakkad.travel.booking;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Plain ids, not User/Destination objects: those belong to other modules.
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "destination_id", nullable = false)
    private Long destinationId;

    // A copy of the name at booking time, so a booking reads correctly on its own.
    @Column(name = "destination_name", nullable = false, length = 120)
    private String destinationName;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private int travellers;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BookingStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Booking() {
    }

    public Booking(Long userId, Long destinationId, String destinationName,
                   LocalDate startDate, LocalDate endDate, int travellers, BigDecimal totalAmount) {
        this.userId = userId;
        this.destinationId = destinationId;
        this.destinationName = destinationName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.travellers = travellers;
        this.totalAmount = totalAmount;
        this.status = BookingStatus.PENDING_PAYMENT;
        this.createdAt = Instant.now();
    }

    // Status changes live here, so a booking can never jump to an invalid state.
    // The Payment step will call these.
    public void confirm() {
        if (status != BookingStatus.PENDING_PAYMENT) {
            throw new IllegalStateException("Only a booking waiting for payment can be confirmed");
        }
        status = BookingStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == BookingStatus.CANCELLED) {
            return;
        }
        status = BookingStatus.CANCELLED;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getDestinationId() { return destinationId; }
    public String getDestinationName() { return destinationName; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getTravellers() { return travellers; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public BookingStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
