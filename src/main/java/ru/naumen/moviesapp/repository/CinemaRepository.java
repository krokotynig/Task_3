package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.naumen.moviesapp.entity.Cinema;

@RepositoryRestResource(path = "cinemas")
public interface CinemaRepository extends CrudRepository<Cinema, Long> {
}
