package br.org.teamparo.familia;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "familia")
public class Familia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String protocolo;

    // Responsável
    private String responsavelNome;
    private String parentesco;
    private String email;
    private String telefone;
    private String cidade;
    private String uf;

    // Pessoa atípica
    private String pessoaNome;
    private LocalDate nascimento;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "familia_diagnosticos", joinColumns = @JoinColumn(name = "familia_id"))
    @Column(name = "diagnostico")
    private List<String> diagnosticos;

    private boolean temLaudo;
    private boolean emAcompanhamento;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "familia_apoios", joinColumns = @JoinColumn(name = "familia_id"))
    @Column(name = "apoio")
    private List<String> apoios;

    @Column(length = 2000)
    private String observacoes;

    private boolean consentimento;

    @Column(nullable = false)
    private Instant criadoEm = Instant.now();

    protected Familia() { }

    public Long getId() { return id; }
    public String getProtocolo() { return protocolo; }
    public void setProtocolo(String protocolo) { this.protocolo = protocolo; }

    public String getResponsavelNome() { return responsavelNome; }
    public void setResponsavelNome(String v) { this.responsavelNome = v; }
    public String getParentesco() { return parentesco; }
    public void setParentesco(String v) { this.parentesco = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String v) { this.telefone = v; }
    public String getCidade() { return cidade; }
    public void setCidade(String v) { this.cidade = v; }
    public String getUf() { return uf; }
    public void setUf(String v) { this.uf = v; }

    public String getPessoaNome() { return pessoaNome; }
    public void setPessoaNome(String v) { this.pessoaNome = v; }
    public LocalDate getNascimento() { return nascimento; }
    public void setNascimento(LocalDate v) { this.nascimento = v; }
    public List<String> getDiagnosticos() { return diagnosticos; }
    public void setDiagnosticos(List<String> v) { this.diagnosticos = v; }
    public boolean isTemLaudo() { return temLaudo; }
    public void setTemLaudo(boolean v) { this.temLaudo = v; }
    public boolean isEmAcompanhamento() { return emAcompanhamento; }
    public void setEmAcompanhamento(boolean v) { this.emAcompanhamento = v; }

    public List<String> getApoios() { return apoios; }
    public void setApoios(List<String> v) { this.apoios = v; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String v) { this.observacoes = v; }
    public boolean isConsentimento() { return consentimento; }
    public void setConsentimento(boolean v) { this.consentimento = v; }

    public Instant getCriadoEm() { return criadoEm; }
}
