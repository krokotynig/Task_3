package ru.naumen.moviesapp.dao;

import java.util.List;
import ru.naumen.moviesapp.entity.Screening;

public interface ScreeningRepositoryCustom {
    // Поиск сеансов по диапазону цены и формату
    List<Screening> findByPrice(Double minPrice, Double maxPrice, String format);
}
