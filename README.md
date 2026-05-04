# 🚗 Loja de Carros

Projeto fullstack desenvolvido para aprender Angular + Spring Boot com a metodologia **Outside-In** — o frontend dita o contrato, o backend entrega.

---

## 📌 Visão Geral

| Camada | Tecnologia | Porta |
|---|---|---|
| Frontend | Angular 21 | 4200 |
| Backend | Spring Boot 4.0.6 | 8080 |
| Banco de Dados | PostgreSQL 16 | 5432 |
| Admin do Banco | pgAdmin 4 | 5050 |

---

## 🧠 Metodologia — Outside-In

Em vez de sair fazendo CRUD sem saber pra que serve, a ideia é:

1. **Criar a tela primeiro** — o frontend mostra o que precisa exibir
2. **Ver o erro no F12** — o navegador reclama que a API não existe
3. **Criar o backend** — exatamente o que a tela pediu, nem mais, nem menos

```
Tela (Angular)
    ↓ vê o que precisa exibir
Service (Angular)
    ↓ chama a API e recebe o erro no F12
Controller (Spring Boot)
    ↓ recebe a requisição
Service (Spring Boot)
    ↓ regras de negócio
Repository
    ↓ acessa o banco
Model/Entity
    → representa a tabela
```

---

## 🖥️ Frontend — Angular 21

### Pré-requisitos
- Node.js v24+
- npm v11+
- Angular CLI: `npm install -g @angular/cli`

### Extensões VSCode recomendadas
- Angular Language Service
- Angular Snippets (John Papa)
- Prettier - Code Formatter
- Rainbow Brackets

### Instalação

```bash
cd Documents/angular-projects
ng new loja-carros
cd loja-carros
ng serve
```

Acessa em: `http://localhost:4200`

### Estrutura do projeto Angular

```
loja-carros/
└── src/
    └── app/
        ├── pages/
        │   └── lista-carros/
        │       ├── lista-carros.ts       ← lógica do componente
        │       ├── lista-carros.html     ← template
        │       └── lista-carros.css      ← estilos
        ├── services/
        │   └── carro.ts                 ← chama a API
        ├── app.ts                       ← componente raiz
        ├── app.html                     ← template raiz
        ├── app.config.ts                ← configurações globais
        └── app.routes.ts                ← rotas da aplicação
```

### Conceitos importantes do Angular

#### Componentes
Todo pedaço de tela é um componente com 3 arquivos:
- `.ts` → lógica e dados
- `.html` → o que aparece na tela
- `.css` → como aparece

```bash
# Criar um componente
ng generate component pages/lista-carros
```

#### Services
Responsável por chamar APIs externas. Separa a lógica de comunicação do componente.

```bash
# Criar um service
ng generate service services/carro
```

#### @for — Nova sintaxe (Angular 17+)
```html
@for (carro of carros; track carro.id) {
  <div class="card">
    <h3>{{ carro.nome }}</h3>
    <p>{{ carro.marca }}</p>
    <span>R$ {{ carro.preco }}</span>
  </div>
}
```

#### HttpClient — Configuração obrigatória
Em `app.config.ts`:
```typescript
import { provideHttpClient } from '@angular/common/http';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient()   // ← obrigatório para chamadas HTTP
  ]
};
```

### Arquivos principais

**`src/app/services/carro.ts`**
```typescript
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class CarroService {
  private apiUrl = 'http://localhost:8080/carros';

  constructor(private http: HttpClient) {}

  listar() {
    return this.http.get(this.apiUrl);
  }
}
```

**`src/app/pages/lista-carros/lista-carros.ts`**
```typescript
import { Component, OnInit } from '@angular/core';
import { CarroService } from '../../services/carro';

@Component({
  selector: 'app-lista-carros',
  imports: [],
  templateUrl: './lista-carros.html',
  styleUrl: './lista-carros.css',
})
export class ListaCarros implements OnInit {
  carros: any[] = [];

  constructor(private carroService: CarroService) {}

  ngOnInit() {
    this.carroService.listar().subscribe((dados: any) => {
      this.carros = dados;
    });
  }
}
```

**`src/app/pages/lista-carros/lista-carros.html`**
```html
<section class="container">
  <h2>Carros disponíveis</h2>

  @for (carro of carros; track carro.id) {
    <div class="card">
      <h3>{{ carro.nome }}</h3>
      <p>{{ carro.marca }}</p>
      <span>R$ {{ carro.preco }}</span>
    </div>
  }
</section>
```

**`src/app/app.html`**
```html
<h1>Loja de Carros</h1>
<app-lista-carros />
```

**`src/app/app.ts`**
```typescript
import { Component } from '@angular/core';
import { ListaCarros } from './pages/lista-carros/lista-carros';

@Component({
  selector: 'app-root',
  imports: [ListaCarros],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {}
```

---

## ☕ Backend — Spring Boot 4.0.6

### Pré-requisitos
- Java 25
- IntelliJ IDEA
- Maven

### Dependências (Spring Initializr)
- Spring Web
- Spring Boot DevTools
- Spring Data JPA
- Lombok
- PostgreSQL Driver

Gerar em: [https://start.spring.io](https://start.spring.io)

### Estrutura do projeto Spring Boot

```
loja-carros-api/
└── src/main/java/com/washiner/loja_carros_api/
    ├── controller/
    │   └── CarroController.java
    ├── domain/
    │   └── entity/
    │       └── CarroModel.java
    ├── service/
    │   └── CarroService.java
    └── repository/
        └── CarroRepository.java
```

### Arquivos principais

**`CarroModel.java`**
```java
@Entity
@Table(name = "carros")
@Getter @Setter @ToString
@NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class CarroModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private BigDecimal preco;
}
```

**`CarroRepository.java`**
```java
public interface CarroRepository extends JpaRepository<CarroModel, Long> {}
```

**`CarroService.java`**
```java
@Service
@RequiredArgsConstructor
public class CarroService {

    private final CarroRepository carroRepository;

    public List<CarroModel> listarCarrosService() {
        return carroRepository.findAll();
    }
}
```

**`CarroController.java`**
```java
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
@RestController
@RequestMapping("/carros")
public class CarroController {

    private final CarroService carroService;

    @GetMapping
    public ResponseEntity<List<CarroModel>> listarCarros() {
        return ResponseEntity.ok(carroService.listarCarrosService());
    }
}
```

### `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/loja_carros
spring.datasource.username=admin
spring.datasource.password=admin123

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 🐳 Banco de Dados — Docker

### `docker-compose.yml`

```yaml
services:
  postgres:
    image: postgres:16
    container_name: loja-carros-db
    environment:
      POSTGRES_DB: loja_carros
      POSTGRES_USER: admin
      POSTGRES_PASSWORD: admin123
    ports:
      - "5432:5432"

  pgadmin:
    image: dpage/pgadmin4
    container_name: loja-carros-pgadmin
    environment:
      PGADMIN_DEFAULT_EMAIL: admin@admin.com
      PGADMIN_DEFAULT_PASSWORD: admin123
    ports:
      - "5050:80"
    depends_on:
      - postgres
```

### Subir o banco

```bash
docker-compose up -d
```

### Dados de exemplo

```sql
INSERT INTO carros (nome, marca, preco) VALUES ('Fusca', 'Volkswagen', 35000);
INSERT INTO carros (nome, marca, preco) VALUES ('Civic', 'Honda', 120000);
INSERT INTO carros (nome, marca, preco) VALUES ('Corolla', 'Toyota', 140000);
INSERT INTO carros (nome, marca, preco) VALUES ('Onix', 'Chevrolet', 90000);
```

### Acesso ao pgAdmin

- URL: `http://localhost:5050`
- Email: `admin@admin.com`
- Senha: `admin123`

---

## 🌐 CORS

O navegador bloqueia chamadas entre portas diferentes (4200 → 8080).

**Solução rápida (estudo):**
```java
@CrossOrigin(origins = "http://localhost:4200")
```

**Solução profissional (mercado):**
```java
@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedMethods("GET", "POST", "PUT", "DELETE");
            }
        };
    }
}
```

---

## 🚀 Como rodar o projeto completo

```bash
# 1. Subir o banco
docker-compose up -d

# 2. Rodar o Spring Boot
# → Pelo IntelliJ: botão Run

# 3. Rodar o Angular
cd loja-carros
ng serve

# 4. Acessar
# Frontend: http://localhost:4200
# Backend:  http://localhost:8080/carros
# pgAdmin:  http://localhost:5050
```

> ⚠️ Se o PC hibernar, reinicie o Spring Boot no IntelliJ.

---

## 📋 Próximos passos

- [ ] DTO de resposta (`CarroResponse`)
- [ ] Busca por ID — `GET /carros/{id}`
- [ ] Formulário de cadastro no Angular
- [ ] `POST /carros` no Spring Boot
- [ ] Configuração global de CORS
- [ ] Flyway para migrations versionadas

## Criado por: Washiner Takeuchi
