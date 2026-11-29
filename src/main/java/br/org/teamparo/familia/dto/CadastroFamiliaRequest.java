package br.org.teamparo.familia.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

/** Dados do formulário público de cadastro de famílias atípicas. */
public record CadastroFamiliaRequest(
        @NotBlank @Size(min = 3) String responsavelNome,
        @NotBlank String parentesco,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 10) String telefone,
        @NotBlank String cidade,
        @NotBlank @Size(min = 2, max = 2) String uf,

        @NotBlank String pessoaNome,
        @NotNull @PastOrPresent LocalDate nascimento,
        @NotEmpty List<@NotBlank String> diagnosticos,
        boolean temLaudo,
        boolean emAcompanhamento,

        List<@NotBlank String> apoios,
        @Size(max = 2000) String observacoes,

        @AssertTrue(message = "É preciso aceitar o consentimento (LGPD).") boolean consentimento
) { }
