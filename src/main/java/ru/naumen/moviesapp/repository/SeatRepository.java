package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import ru.naumen.moviesapp.entity.Seat;

public interface SeatRepository extends CrudRepository<Seat, Long> {
}
