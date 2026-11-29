# TEAMPARO — Backend (API)

API em **Spring Boot 3 / Java 21** para o site da TEAMPARO: autenticação do admin
(JWT + BCrypt) e os dados institucionais (eventos, doações, voluntários, dashboard)
e o **cadastro público de famílias atípicas**.

Implementa o contrato descrito no `SECURITY.md` do front-end.

## Rodar

```bash
./mvnw spring-boot:run      # ou: mvn spring-boot:run
# API em http://localhost:8080
```

Banco **H2 em memória** no perfil padrão (sem instalação). Para produção, troque
para PostgreSQL em `application.yml` e use variáveis de ambiente para segredos.

### Variáveis de ambiente (produção)

| Variável | Para quê |
|---|---|
| `TEAMPARO_SECURITY_JWT_SECRET` | Segredo do JWT (≥ 32 bytes, Base64). **Obrigatório.** |
| `TEAMPARO_ADMIN_USERNAME` / `TEAMPARO_ADMIN_PASSWORD` | Usuário admin semeado no primeiro boot. |

> Em dev, o admin padrão é `admin` / `teamparo@2026` (um aviso é logado no boot).
> Troque em produção.

## Endpoints

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/api/auth/login` | público | `{username,password}` → `{token,user}` |
| POST | `/api/auth/logout` | público | stateless (cliente descarta o token) |
| POST | `/api/familias` | **público** | cadastro de famílias (site) → `{protocolo}` |
| GET | `/api/familias` | ADMIN | lista os cadastros |
| GET | `/api/eventos` | ADMIN | lista eventos |
| GET | `/api/doacoes` | ADMIN | lista doações |
| GET | `/api/voluntarios` | ADMIN | lista voluntários |
| GET | `/api/dashboard` | ADMIN | resumo do painel |

## Segurança (resumo)

- **JWT** stateless (HS256) + **BCrypt** nas senhas.
- Autorização por papel **ADMIN** em `/api/**` (exceto login/logout e POST de famílias).
- **Throttling de login**: bloqueio após N tentativas (configurável).
- **CORS** restrito às origens do front (`teamparo.cors.allowed-origins`).
- **Validação** (Bean Validation) nas entradas; mensagens de erro genéricas.
- Cabeçalhos de segurança (HSTS, X-Frame-Options DENY, X-Content-Type-Options, Referrer-Policy).
- CSRF desabilitado por ser API stateless com token no header. **Se migrar para cookie
  httpOnly, reabilite o CSRF.**

## Integração com o front (Angular)

No front, em `src/environments/environment.ts`, aponte `apiUrl` para esta API e
mantenha `useMockAuth: false`. O front já envia `Authorization: Bearer <token>`.

## Estrutura

```
src/main/java/br/org/teamparo/
  auth/         # login/logout + DTOs
  security/     # JwtService, JwtAuthFilter, LoginAttemptService, SecurityConfig
  user/         # Usuario, reppositório, UserDetailsService
  evento/ doacao/ voluntario/ dashboard/   # domínios do admin
  familia/      # cadastro público de famílias atípicas
  bootstrap/    # DataSeeder (admin + dados de exemplo)
  config/       # tratamento de erros
```
