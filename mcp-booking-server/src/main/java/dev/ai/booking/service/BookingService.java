package dev.ai.booking.service;

import dev.ai.booking.model.Booking;
import dev.ai.booking.model.BookingStatus;
import dev.ai.booking.model.Category;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class BookingService {

    private final Map<Long, Booking> bookings = new ConcurrentHashMap<>();

    public BookingService() {
        bookings.put(12345L, new Booking(12345L, "John Doe", "Tesouros do Egito",
                LocalDate.now().plusMonths(2),
                LocalDate.now().plusMonths(2).plusDays(8), BookingStatus.CONFIRMED, Category.TREASURES));

        bookings.put(67890L, new Booking(67890L, "Jane Smith", "Aventura Amazônia",
                LocalDate.now().plusMonths(2),
                LocalDate.now().plusMonths(2).plusDays(8), BookingStatus.CONFIRMED, Category.ADVENTURE));

        bookings.put(98765L, new Booking(98765L, "Peter Jones", "Trilha Inca",
                LocalDate.now().plusMonths(2),
                LocalDate.now().plusMonths(2).plusDays(8), BookingStatus.CONFIRMED, Category.ADVENTURE));
    }

    public Optional<Booking> getBookingDetails(long bookingId, String customerName) {
        return Optional.ofNullable(bookings.get(bookingId))
                .filter(booking -> booking.customerName().equals(customerName));
    }

    public List<Booking> findBookingsByCustomer(String customerName) {
        return bookings.values().stream()
                .filter(booking -> booking.customerName().equals(customerName))
                .toList();
    }

    public List<Booking> findPackagesByCategory(Category category) {
        return bookings.values().stream()
                .filter(booking -> booking.category() == category)
                .toList();
    }

    public Optional<Booking> cancelBooking(long bookingId, String customerName) {
        return getBookingDetails(bookingId, customerName)
                .map(booking -> {
                    Booking cancelledBooking = new Booking(
                            booking.id(),
                            booking.customerName(),
                            booking.destination(),
                            booking.startDate(),
                            booking.endDate(),
                            BookingStatus.CANCELLED,
                            booking.category()
                    );
                    bookings.replace(bookingId, cancelledBooking);
                    return cancelledBooking;
                });
    }
}
