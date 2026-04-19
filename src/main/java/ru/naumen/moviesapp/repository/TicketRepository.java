package ru.naumen.moviesapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.naumen.moviesapp.dao.TicketRepositoryCustom;
import ru.naumen.moviesapp.entity.Ticket;

@RepositoryRestResource(path = "tickets")
public interface TicketRepository extends CrudRepository<Ticket, Long>, TicketRepositoryCustom {
    // Найти билеты по названию фильма
    @Query("FROM Ticket t WHERE t.screening.movie.title = :title")
    List<Ticket> findByMovieTitle(String title);
}
