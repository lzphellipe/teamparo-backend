package br.org.teamparo.dashboard;

import br.org.teamparo.doacao.DoacaoRepository;
import br.org.teamparo.evento.EventoRepository;
import br.org.teamparo.evento.EventoStatus;
import br.org.teamparo.voluntario.VoluntarioRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DoacaoRepository doacoes;
    private final VoluntarioRepository voluntarios;
    private final EventoRepository eventos;

    public DashboardController(DoacaoRepository doacoes, VoluntarioRepository voluntarios, EventoRepository eventos) {
        this.doacoes = doacoes;
        this.voluntarios = voluntarios;
        this.eventos = eventos;
    }

    @GetMapping
    public ResumoDto resumo() {
        return new ResumoDto(
                doacoes.count(),
                doacoes.somaTotal(),
                doacoes.countByRecorrenteTrue(),
                voluntarios.countByAtivoTrue(),
                eventos.countByStatus(EventoStatus.AGENDADO)
        );
    }
}
