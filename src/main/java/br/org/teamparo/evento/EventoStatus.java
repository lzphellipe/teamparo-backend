package br.org.teamparo.evento;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Status do evento — serializa em minúsculas para casar com o front. */
public enum EventoStatus {
    AGENDADO, REALIZADO, CANCELADO;

    @JsonValue
    public String json() {
        return name().toLowerCase();
    }

    @JsonCreator
    public static EventoStatus from(String v) {
        return valueOf(v.toUpperCase());
    }
}
