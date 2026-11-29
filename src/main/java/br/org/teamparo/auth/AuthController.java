package br.org.teamparo.auth;

import br.org.teamparo.auth.dto.LoginRequest;
import br.org.teamparo.auth.dto.LoginResponse;
import br.org.teamparo.auth.dto.UserDto;
import br.org.teamparo.security.JwtService;
import br.org.teamparo.security.LoginAttemptService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final LoginAttemptService loginAttempt;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtService jwtService,
                          LoginAttemptService loginAttempt) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.loginAttempt = loginAttempt;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        final String chave = req.username().toLowerCase();

        if (loginAttempt.bloqueado(chave)) {
            // 429: muitas tentativas. Mensagem genérica.
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(Map.of("error", "muitas_tentativas"));
        }

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username(), req.password()));

            loginAttempt.sucesso(chave);

            List<String> roles = auth.getAuthorities().stream()
                    .map(a -> a.getAuthority().replaceFirst("^ROLE_", ""))
                    .toList();

            String token = jwtService.gerarToken(auth.getName(), roles);
            return ResponseEntity.ok(new LoginResponse(token, new UserDto(auth.getName(), roles)));

        } catch (org.springframework.security.core.AuthenticationException e) {
            loginAttempt.falhou(chave);
            // Mensagem genérica: não revela se o usuário existe.
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "credenciais_invalidas"));
        }
    }

    /**
     * Stateless: o cliente apenas descarta o token. Mantido para o front chamar.
     * Para invalidação real do token no servidor, use lista de revogação + expiração curta.
     */
    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        return ResponseEntity.noContent().build();
    }
}
