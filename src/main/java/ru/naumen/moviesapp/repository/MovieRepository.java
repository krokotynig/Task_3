package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import ru.naumen.moviesapp.entity.Movie;

public interface MovieRepository extends CrudRepository<Movie, Long> {
}
