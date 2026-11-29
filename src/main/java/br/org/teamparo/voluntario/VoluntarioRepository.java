package br.org.teamparo.voluntario;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VoluntarioRepository extends JpaRepository<Voluntario, Long> {
    long countByAtivoTrue();
}
