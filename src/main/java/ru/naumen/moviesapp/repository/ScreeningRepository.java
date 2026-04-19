package ru.naumen.moviesapp.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import ru.naumen.moviesapp.dao.ScreeningRepositoryCustom;
import ru.naumen.moviesapp.entity.Screening;

public interface ScreeningRepository extends CrudRepository<Screening, Long>, ScreeningRepositoryCustom {
    // Поиск сеансов по диапазону цены и формату
    List<Screening> findByPrice(Double minPrice, Double maxPrice, String format);
}
