package ru.naumen.moviesapp.repository;

import org.springframework.data.repository.CrudRepository;
import ru.naumen.moviesapp.entity.Hall;

public interface HallRepository extends CrudRepository<Hall, Long> {
}
