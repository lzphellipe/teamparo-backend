package br.org.teamparo.evento;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    long countByStatus(EventoStatus status);
}
