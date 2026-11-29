package br.org.teamparo.familia;

import br.org.teamparo.familia.dto.CadastroFamiliaRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api/familias")
public class FamiliaController {

    private final FamiliaRepository repository;

    public FamiliaController(FamiliaRepository repository) {
        this.repository = repository;
    }

    /** Público: recebe o cadastro do site. Retorna o protocolo gerado. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> cadastrar(@Valid @RequestBody CadastroFamiliaRequest req) {
        Familia f = new Familia();
        f.setResponsavelNome(req.responsavelNome());
        f.setParentesco(req.parentesco());
        f.setEmail(req.email());
        f.setTelefone(req.telefone());
        f.setCidade(req.cidade());
        f.setUf(req.uf().toUpperCase());
        f.setPessoaNome(req.pessoaNome());
        f.setNascimento(req.nascimento());
        f.setDiagnosticos(req.diagnosticos());
        f.setTemLaudo(req.temLaudo());
        f.setEmAcompanhamento(req.emAcompanhamento());
        f.setApoios(req.apoios() == null ? List.of() : req.apoios());
        f.setObservacoes(req.observacoes());
        f.setConsentimento(req.consentimento());
        f.setProtocolo(gerarProtocolo());

        repository.save(f);
        return Map.of("protocolo", f.getProtocolo());
    }

    /** Restrito (ROLE_ADMIN): lista os cadastros recebidos. */
    @GetMapping
    public List<Familia> listar() {
        return repository.findAll();
    }

    private String gerarProtocolo() {
        String p;
        do {
            p = "TP-" + String.format("%06d", ThreadLocalRandom.current().nextInt(1_000_000));
        } while (repository.existsByProtocolo(p));
        return p;
    }
}
