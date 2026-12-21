# API de Gerenciamento de Produtos

API REST desenvolvida com Java e Spring Boot para operações CRUD de produtos.

## Tecnologias

Java 17 · Spring Boot · Spring Data JPA · H2 · Maven

## Executar

Na raiz do projeto, no Windows:

```powershell
.mvnw.cmd spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Endpoints

Base: `/api/produtos`

| Método | Rota | Ação |
|---|---|---|
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Buscar produto por ID |
| POST | `/api/produtos` | Criar produto |
| PUT | `/api/produtos/{id}` | Atualizar produto |
| DELETE | `/api/produtos/{id}` | Excluir produto |

## Exemplo de criação

Envie uma requisição POST para `http://localhost:8080/api/produtos` com o JSON:

```json
{
  "nome": "Celular",
  "descricao": "Modelo de exemplo",
  "preco": 3000.0,
  "status": "DISPONIVEL"
}
```

Status disponíveis: `DISPONIVEL`, `ESGOTADO` e `INATIVO`.

O banco H2 é utilizado para persistência local de estudos.