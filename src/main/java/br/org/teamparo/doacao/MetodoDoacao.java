package br.org.teamparo.doacao;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Método da doação — serializa em minúsculas para casar com o front. */
public enum MetodoDoacao {
    PIX, CARTAO, BOLETO;

    @JsonValue
    public String json() {
        return name().toLowerCase();
    }

    @JsonCreator
    public static MetodoDoacao from(String v) {
        return valueOf(v.toUpperCase());
    }
}
