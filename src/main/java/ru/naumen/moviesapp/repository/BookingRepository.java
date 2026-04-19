package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.naumen.moviesapp.entity.Booking;

@RepositoryRestResource(path = "bookings")
public interface BookingRepository extends CrudRepository<Booking, Long> {
}
