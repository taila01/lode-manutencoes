# Lode Manutenções

Sistema de gerenciamento de equipamentos de poços artesianos, desenvolvido como teste técnico para uma vaga de Desenvolvedor Júnior.

A aplicação permite cadastrar equipamentos, acompanhar seu estado e registrar a necessidade de manutenção. O frontend consome uma API REST desenvolvida em Java, com persistência dos dados no PostgreSQL.

## Funcionalidades

- Cadastro, listagem, edição e exclusão de equipamentos.
- Busca por nome em tempo real e filtro por status.
- Identificação dos status por cores: verde para operacional, amarelo para manutenção necessária e vermelho para crítico.
- Modais para cadastro, edição e confirmação de exclusão.
- Validação dos campos obrigatórios e tratamento de erros.

## Tecnologias utilizadas

- **Backend:** Java 17, Spring Boot, Spring Data JPA, Hibernate e Maven.
- **Frontend:** Vue 3, JavaScript, Vite, CSS e Fetch API.
- **Banco de dados:** PostgreSQL 17.
- **Testes:** JUnit Jupiter 6.1.3 e Mockito.
- **Infraestrutura:** Docker, Docker Compose e Nginx.
- **Versionamento:** Git e GitHub.

## Como executar

### Com Docker (recomendado)

É necessário ter o Docker e o Docker Compose instalados e em execução.

Clone o repositório:

```bash
git clone https://github.com/taila01/lode-manutencoes.git
cd lode-manutencoes
```

Crie o arquivo de configuração a partir do exemplo:

```bash
cp .env.example .env
```

Edite o arquivo `.env` e preencha `DB_PASSWORD` com uma senha de sua escolha. Mantenha `DB_USER=postgres` para a configuração padrão. Caso já exista um banco inicializado, utilize a senha correspondente a ele. O arquivo `.env` não deve ser versionado.

Inicie a aplicação:

```bash
docker compose up --build -d
```

Aguarde a inicialização dos serviços e acesse:

| Serviço | Endereço |
| --- | --- |
| Frontend | http://localhost:8083 |
| API REST | http://localhost:8082/api/equipamentos |
| API pelo Nginx | http://localhost:8083/api/equipamentos |
| PostgreSQL | localhost:5434 |

Para consultar o estado dos containers e os logs:

```bash
docker compose ps
docker compose logs -f
```

Para encerrar a aplicação preservando os dados do banco:

```bash
docker compose down
```

O volume `postgres_data` mantém os dados entre as execuções. Não utilize `docker compose down -v` se quiser preservá-los.

### Ambiente de desenvolvimento local

Para executar o backend e o frontend fora dos containers, é necessário ter Java 17, Node.js 22.18 ou superior na linha 22 (ou Node.js 24.12 ou superior), npm e Docker. O Maven Wrapper já está incluído no projeto.

Com o `.env` configurado, execute na raiz do repositório:

```bash
docker compose stop frontend backend
docker compose up -d postgres
```

Inicie o backend em um terminal (Bash):

```bash
set -a
source .env
set +a
cd backend
./mvnw spring-boot:run
```

Em outro terminal, a partir da raiz do repositório, inicie o frontend:

```bash
cd frontend
npm ci
npm run dev
```

- Frontend: http://localhost:5173
- Backend: http://localhost:8081/api/equipamentos

No desenvolvimento, o proxy do Vite encaminha as requisições `/api` para o Spring Boot. Na execução com Docker, o Nginx realiza esse encaminhamento.

## API REST

Os endpoints estão disponíveis a partir de `/api/equipamentos`.

| Método | Endpoint | Descrição | Sucesso |
| --- | --- | --- | --- |
| GET | `/api/equipamentos` | Listar equipamentos | 200 |
| GET | `/api/equipamentos/{id}` | Buscar equipamento por ID | 200 |
| POST | `/api/equipamentos` | Cadastrar equipamento | 201 |
| PUT | `/api/equipamentos/{id}` | Atualizar equipamento | 200 |
| PATCH | `/api/equipamentos/{id}/status?status=CRITICO` | Alterar somente o status | 200 |
| DELETE | `/api/equipamentos/{id}` | Excluir equipamento | 204 |

### Exemplo de cadastro

Envie uma requisição POST para `/api/equipamentos` com o cabeçalho `Content-Type: application/json` e o seguinte corpo:

```json
{
  "nome": "Bomba submersa",
  "tipo": "Bomba",
  "dataInstalacao": "2026-12-01",
  "status": "OPERACIONAL"
}
```

O ID é gerado automaticamente pelo banco de dados e não precisa ser enviado no cadastro. A data utiliza o formato `AAAA-MM-DD`.

Os valores aceitos para o status são:

- `OPERACIONAL`
- `MANUTENCAO_NECESSARIA`
- `CRITICO`

Requisições inválidas retornam HTTP 400, e a busca ou alteração de um equipamento inexistente retorna HTTP 404.

## Testes

Foram implementados dois testes unitários na classe `EquipamentoServiceTest`:

- Verifica que um equipamento sem nome não pode ser cadastrado.
- Verifica se a alteração de status de operacional para crítico funciona corretamente.

Os testes utilizam Mockito para simular o repository, sem depender de uma conexão real com o banco de dados.

Para executar somente os testes unitários, na pasta `backend`:

```bash
./mvnw -Dtest=EquipamentoServiceTest test
```

Para executar todos os testes, incluindo o teste de carregamento do contexto do Spring Boot, inicie o PostgreSQL e carregue as variáveis de ambiente. A partir da raiz do projeto:

```bash
docker compose up -d postgres
set -a
source .env
set +a
cd backend
./mvnw test
```

Para validar a compilação do frontend, na pasta `frontend`:

```bash
npm ci
npm run build
```

## Organização do projeto

```text
lode-manutencoes/
├── backend/                  # API REST
│   ├── src/main/java/        # Controller, Service, Repository e Model
│   ├── src/main/resources/   # Configurações do Spring Boot
│   ├── src/test/             # Testes Java
│   └── Dockerfile
├── frontend/                # Interface Vue
│   ├── src/components/       # Tabela e modais
│   ├── src/services/         # Requisições à API
│   ├── src/App.vue
│   ├── src/style.css
│   ├── Dockerfile
│   └── nginx.conf
├── compose.yaml
├── .env.example
└── README.md
```

O backend foi organizado em camadas para separar o recebimento das requisições, as regras de negócio e o acesso ao banco de dados. No frontend, os componentes e as requisições HTTP foram separados por responsabilidade, mantendo uma estrutura simples para uma aplicação de página única.

## Desenvolvimento

Minha experiência anterior com frontend é principalmente com React e Next.js. Para este desafio, utilizei Vue 3, aproveitando os conceitos de componentização, estados, propriedades e eventos que já conhecia e adaptando-os à sintaxe do Vue.

O projeto foi desenvolvido em etapas, com commits separados para a configuração inicial, implementação do backend, testes, frontend, Docker e documentação.

## Autora

Taila — [GitHub](https://github.com/taila01)
