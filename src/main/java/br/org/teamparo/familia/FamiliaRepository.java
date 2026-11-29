package br.org.teamparo.familia;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FamiliaRepository extends JpaRepository<Familia, Long> {
    boolean existsByProtocolo(String protocolo);
}
