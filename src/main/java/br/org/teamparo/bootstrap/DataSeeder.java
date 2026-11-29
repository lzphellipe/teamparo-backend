package br.org.teamparo.bootstrap;

import br.org.teamparo.doacao.Doacao;
import br.org.teamparo.doacao.DoacaoRepository;
import br.org.teamparo.doacao.MetodoDoacao;
import br.org.teamparo.evento.Evento;
import br.org.teamparo.evento.EventoRepository;
import br.org.teamparo.evento.EventoStatus;
import br.org.teamparo.user.Usuario;
import br.org.teamparo.user.UsuarioRepository;
import br.org.teamparo.voluntario.Voluntario;
import br.org.teamparo.voluntario.VoluntarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

/** Semeia o usuário admin inicial e dados de exemplo (espelham o mock do front). */
@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private static final String SENHA_PADRAO_DEV = "teamparo@2026";

    private final UsuarioRepository usuarios;
    private final EventoRepository eventos;
    private final DoacaoRepository doacoes;
    private final VoluntarioRepository voluntarios;
    private final PasswordEncoder encoder;
    private final String adminUser;
    private final String adminPassword;

    public DataSeeder(UsuarioRepository usuarios, EventoRepository eventos, DoacaoRepository doacoes,
                      VoluntarioRepository voluntarios, PasswordEncoder encoder,
                      @Value("${teamparo.admin.username}") String adminUser,
                      @Value("${teamparo.admin.password}") String adminPassword) {
        this.usuarios = usuarios;
        this.eventos = eventos;
        this.doacoes = doacoes;
        this.voluntarios = voluntarios;
        this.encoder = encoder;
        this.adminUser = adminUser;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {
        if (!usuarios.existsByUsername(adminUser)) {
            usuarios.save(new Usuario(adminUser, encoder.encode(adminPassword), Set.of("ADMIN")));
            log.info("Usuário admin '{}' criado.", adminUser);
            if (SENHA_PADRAO_DEV.equals(adminPassword)) {
                log.warn("⚠️  Senha de admin padrão de desenvolvimento em uso. "
                        + "Defina TEAMPARO_ADMIN_PASSWORD em produção.");
            }
        }

        if (eventos.count() == 0) {
            eventos.saveAll(List.of(
                new Evento("Roda de conversa: famílias atípicas", LocalDate.of(2026, 7, 12), "Sede TEAMPARO", 28, EventoStatus.AGENDADO),
                new Evento("Oficina de inclusão para educadores", LocalDate.of(2026, 6, 5), "Escola Municipal", 41, EventoStatus.REALIZADO),
                new Evento("Mutirão de orientação sobre direitos", LocalDate.of(2026, 8, 20), "Câmara Municipal", 12, EventoStatus.AGENDADO)
            ));
        }

        if (doacoes.count() == 0) {
            doacoes.saveAll(List.of(
                new Doacao("Maria S.", new BigDecimal("50"), LocalDate.of(2026, 6, 18), MetodoDoacao.PIX, true),
                new Doacao("Anônimo", new BigDecimal("200"), LocalDate.of(2026, 6, 15), MetodoDoacao.PIX, false),
                new Doacao("Empresa Local", new BigDecimal("1000"), LocalDate.of(2026, 6, 10), MetodoDoacao.BOLETO, true),
                new Doacao("João P.", new BigDecimal("30"), LocalDate.of(2026, 6, 8), MetodoDoacao.CARTAO, true)
            ));
        }

        if (voluntarios.count() == 0) {
            voluntarios.saveAll(List.of(
                new Voluntario("Ana Lima", "Psicopedagogia", LocalDate.of(2023, 3, 1), true),
                new Voluntario("Carlos Reis", "Comunicação", LocalDate.of(2024, 9, 15), true),
                new Voluntario("Beatriz N.", "Eventos", LocalDate.of(2025, 1, 20), false)
            ));
        }
    }
}
