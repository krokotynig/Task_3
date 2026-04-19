package ru.naumen.moviesapp.service;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import ru.naumen.moviesapp.entity.Booking;
import ru.naumen.moviesapp.entity.Seat;
import ru.naumen.moviesapp.entity.Screening;

public interface BookingService {
    // Создание брони с билетами
    Booking createBooking(String customerName, String customerEmail, Screening screening, List<Seat> seats);
}
