package br.org.teamparo.voluntario;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/voluntarios")
public class VoluntarioController {

    private final VoluntarioRepository repository;

    public VoluntarioController(VoluntarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Voluntario> listar() {
        return repository.findAll();
    }
}
