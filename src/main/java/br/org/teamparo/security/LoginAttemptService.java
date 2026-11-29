package br.org.teamparo.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Throttling de login em memória: bloqueia após N tentativas por janela.
 *
 * Simples de propósito (sem dependências). Em produção com múltiplas
 * instâncias, use um store compartilhado (Redis) ou um rate limiter no gateway.
 */
@Service
public class LoginAttemptService {

    private final int maxAttempts;
    private final long lockMillis;
    private final ConcurrentHashMap<String, Tentativa> mapa = new ConcurrentHashMap<>();

    public LoginAttemptService(
            @Value("${teamparo.security.login.max-attempts}") int maxAttempts,
            @Value("${teamparo.security.login.lock-minutes}") long lockMinutes) {
        this.maxAttempts = maxAttempts;
        this.lockMillis = lockMinutes * 60_000;
    }

    public boolean bloqueado(String chave) {
        Tentativa t = mapa.get(chave);
        if (t == null) return false;
        if (t.contador >= maxAttempts) {
            if (Instant.now().toEpochMilli() - t.ultima < lockMillis) return true;
            mapa.remove(chave); // janela expirou
        }
        return false;
    }

    public void falhou(String chave) {
        mapa.compute(chave, (k, t) -> {
            if (t == null) t = new Tentativa();
            t.contador++;
            t.ultima = Instant.now().toEpochMilli();
            return t;
        });
    }

    public void sucesso(String chave) {
        mapa.remove(chave);
    }

    private static final class Tentativa {
        int contador;
        long ultima;
    }
}
