package br.org.teamparo.dashboard;

import java.math.BigDecimal;

/** Resumo do painel — espelha o objeto consumido pelo front (AdminDataService.getResumo). */
public record ResumoDto(
        long doadores,
        BigDecimal totalDoado,
        long recorrentes,
        long voluntariosAtivos,
        long eventosAgendados
) { }
