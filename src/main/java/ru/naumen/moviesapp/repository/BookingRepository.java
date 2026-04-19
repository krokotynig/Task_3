package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import ru.naumen.moviesapp.entity.Booking;

public interface BookingRepository extends CrudRepository<Booking, Long> {
}
