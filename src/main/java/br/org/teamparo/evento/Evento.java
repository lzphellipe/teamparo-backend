package br.org.teamparo.evento;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "evento")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private LocalDate data;

    private String local;

    private int inscritos;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventoStatus status;

    protected Evento() { }

    public Evento(String nome, LocalDate data, String local, int inscritos, EventoStatus status) {
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.inscritos = inscritos;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public LocalDate getData() { return data; }
    public String getLocal() { return local; }
    public int getInscritos() { return inscritos; }
    public EventoStatus getStatus() { return status; }
}
