package br.org.teamparo.voluntario;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "voluntario")
public class Voluntario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String area;

    @Column(nullable = false)
    private LocalDate desde;

    private boolean ativo;

    protected Voluntario() { }

    public Voluntario(String nome, String area, LocalDate desde, boolean ativo) {
        this.nome = nome;
        this.area = area;
        this.desde = desde;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getArea() { return area; }
    public LocalDate getDesde() { return desde; }
    public boolean isAtivo() { return ativo; }
}
