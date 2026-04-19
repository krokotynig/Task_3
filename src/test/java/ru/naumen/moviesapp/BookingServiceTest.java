package ru.naumen.moviesapp;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ru.naumen.moviesapp.entity.Seat;
import ru.naumen.moviesapp.entity.Screening;
import ru.naumen.moviesapp.repository.BookingRepository;
import ru.naumen.moviesapp.repository.ScreeningRepository;
import ru.naumen.moviesapp.repository.SeatRepository;
import ru.naumen.moviesapp.service.BookingService;

@SpringBootTest
class BookingServiceTest {
    @Autowired
    private BookingService bookingService;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ScreeningRepository screeningRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Test
    void testCreateBooking() {
        var screening = new Screening();
        screening.setPrice(10.0);
        screeningRepository.save(screening);

        var seat = new Seat();
        seat.setSeatNumber(1);
        seatRepository.save(seat);

        var booking = bookingService.createBooking(
                UUID.randomUUID().toString(),
                "test@mail.com",
                screening,
                List.of(seat)
        );

        var found = bookingRepository.findById(booking.getId());

        Assertions.assertTrue(found.isPresent());
    }

    @Test
    void testCreateBookingRollback() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            bookingService.createBooking(
                    "Test",
                    "test@mail.com",
                    null,
                    List.of()
            );
        });
    }
}
