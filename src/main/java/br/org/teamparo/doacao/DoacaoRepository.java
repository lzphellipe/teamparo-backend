package br.org.teamparo.doacao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;

public interface DoacaoRepository extends JpaRepository<Doacao, Long> {
    long countByRecorrenteTrue();

    @Query("select coalesce(sum(d.valor), 0) from Doacao d")
    BigDecimal somaTotal();
}
