package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import ru.naumen.moviesapp.entity.Cinema;

public interface CinemaRepository extends CrudRepository<Cinema, Long> {
}
