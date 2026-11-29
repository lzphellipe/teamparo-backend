package br.org.teamparo.doacao;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "doacao")
public class Doacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String doador;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private LocalDate data;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetodoDoacao metodo;

    private boolean recorrente;

    protected Doacao() { }

    public Doacao(String doador, BigDecimal valor, LocalDate data, MetodoDoacao metodo, boolean recorrente) {
        this.doador = doador;
        this.valor = valor;
        this.data = data;
        this.metodo = metodo;
        this.recorrente = recorrente;
    }

    public Long getId() { return id; }
    public String getDoador() { return doador; }
    public BigDecimal getValor() { return valor; }
    public LocalDate getData() { return data; }
    public MetodoDoacao getMetodo() { return metodo; }
    public boolean isRecorrente() { return recorrente; }
}
