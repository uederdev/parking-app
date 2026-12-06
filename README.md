# Parking API

## Documentação da API

Com a aplicação em execução, acesse o Swagger UI em `http://localhost:8080/swagger-ui.html` para consultar e experimentar os endpoints.

A especificação OpenAPI também está disponível em `http://localhost:8080/api-docs` (JSON) e `http://localhost:8080/api-docs.yaml` (YAML). Ajuste a porta se a aplicação estiver configurada para usar outra.

## Usuários

O endereço base é `/api/v1/usuarios`. Os exemplos usam dados fictícios e devem ser enviados como JSON (`Content-Type: application/json`). A senha não é retornada nas respostas.

| Método | Caminho | Descrição | Respostas principais |
| --- | --- | --- | --- |
| GET | `/api/v1/usuarios` | Lista os usuários; retorna `[]` se não houver registros. | `200` |
| POST | `/api/v1/usuarios` | Cadastra um usuário. | `201`, `400`, `409` |
| GET | `/api/v1/usuarios/{id}` | Busca por UUID. | `200`, `404` |
| PATCH | `/api/v1/usuarios/{id}` | Altera a senha. | `200`, `400`, `404` |

### Cadastro

O `username` deve ser um e-mail não vazio, com pelo menos 3 caracteres e ainda não cadastrado. A senha deve ter pelo menos 6 caracteres. O perfil inicial é `ROLE_USER`.

```json
{"username":"ana@example.com","password":"senha123"}
```

Exemplo de resposta `201` (o identificador é gerado pela aplicação):

```json
{"id":"123e4567-e89b-12d3-a456-426614174000","username":"ana@example.com","role":"ROLE_USER"}
```

A resposta também contém o cabeçalho `Location`. A listagem retorna um array de objetos no mesmo formato; a busca e a alteração de senha retornam um único objeto.

### Alteração de senha

Envie para `PATCH /api/v1/usuarios/123e4567-e89b-12d3-a456-426614174000`, substituindo o UUID pelo identificador real:

```json
{"actualPassword":"senha123","newPassword":"novaSenha123","confirmPassword":"novaSenha123"}
```

A senha atual deve conferir, a nova deve ser diferente da atual e a confirmação deve coincidir. As comparações ignoram diferenças de maiúsculas e minúsculas. Atualmente, as restrições de tamanho e preenchimento declaradas no DTO não são aplicadas automaticamente neste endpoint; envie todos os campos.

### Erros

Os erros tratados incluem `400` para dados inválidos ou regras de negócio, `404` para usuário inexistente e `409` para cadastro duplicado. Exemplo de `400` na alteração de senha:

```json
{
  "message": "A senha atual não confere",
  "codeError": 400,
  "messageError": "Bad Request",
  "timestamp": "06/12/2026 15:30:00",
  "path": "/api/v1/usuarios/123e4567-e89b-12d3-a456-426614174000",
  "method": "PATCH"
}
```

Erros de validação do cadastro também incluem `errors`, um objeto com os campos inválidos e suas mensagens. Erros inesperados retornam `500`.