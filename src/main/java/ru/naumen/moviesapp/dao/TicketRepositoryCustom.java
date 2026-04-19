package ru.naumen.moviesapp.dao;

import java.util.List;
import ru.naumen.moviesapp.entity.Ticket;

public interface TicketRepositoryCustom {
    // Найти билеты по названию фильма
    List<Ticket> findByMovieTitle(String title);
}
