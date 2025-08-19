# 🚀 Fórum Hub - Plataforma de Discussão Colaborativa

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2%2B-brightgreen?style=for-the-badge&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-blue?style=for-the-badge&logo=mysql)
![JWT](https://img.shields.io/badge/JWT-Auth0-yellow?style=for-the-badge&logo=jsonwebtokens)
<div align="center">
  <img src="https://media.giphy.com/media/L1R1tvI9svkIWwpVYr/giphy.gif" width="200" alt="Forum Hub Logo">
</div>

## 📋 Sobre o Projeto

O **Fórum Hub** é uma plataforma inspirada no Fórum da Alura, desenvolvida para facilitar a troca de conhecimentos entre estudantes e profissionais de tecnologia. Uma aplicação RESTful completa onde usuários podem criar tópicos, compartilhar dúvidas e soluções, e colaborar em discussões sobre diversos cursos.

> 💡 *"O conhecimento se multiplica quando compartilhado"*

## ✨ Funcionalidades

### ✅ Implementadas
| Funcionalidade | Descrição |
|----------------|-----------|
| 🔐 Autenticação JWT | Sistema seguro de autenticação com tokens |
| 📝 CRUD Básico de Tópicos | Criar, ler, atualizar e deletar tópicos |
| 👥 Gestão de Usuários | Registro e gestão de perfis de usuários |
| 📚 Categorização por Cursos | Organização de tópicos por área de conhecimento |

### 🚧 Futuras Implementações
| Funcionalidade | Descrição | Previsão |
|----------------|-----------|----------|
| 🛡️ Autorização por Roles | Controle de acesso baseado em permissões | v1.1 |
| 💬 Sistema de Respostas | Comentários em tópicos | v1.2 |
| 🔍 Busca Avançada | Filtros e pesquisa por conteúdo | v1.3 |

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 17+** - Linguagem principal
- **Spring Boot 3.2+** - Framework backend
- **Spring Security** - Autenticação e autorização
- **JWT (Auth0)** - Tokens de autenticação
- **MySQL 8.0+** - Banco de dados relacional
- **JPA/Hibernate** - ORM e persistência de dados
- **Maven** - Gerenciamento de dependências

### Ferramentas de Desenvolvimento
- **IntelliJ IDEA** - IDE principal
- **Postman/Insomnia** - Teste de APIs
## 🚀 Como Executar o Projeto

### Pré-requisitos
- Java 17 ou superior
- MySQL 8.0 ou superior
- Maven 3.6 ou superior
- IntelliJ IDEA (recomendado) ou outra IDE Java

### 📥 Clone o Repositório
```bash
git clone https://github.com/seu-usuario/forumhub.git
cd forumhub
```

### 🗄️ Configure o Banco de Dados
1. Crie um database MySQL chamado `forumhub`
2. Configure as credenciais no `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=seu-usuario
spring.datasource.password=sua-senha
```

### 🎯 Execute a Aplicação
```bash
# Via Maven
mvn spring-boot:run

# Ou execute diretamente a classe ForumHubApplication
```

## 📬 Endpoints da API

### Autenticação
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/auth/registro` | Registra novo usuário |
| POST | `/auth/login` | Autentica e retorna token JWT |

### Tópicos
| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| GET | `/topicos` | Lista todos os tópicos | Opcional |
| POST | `/topicos` | Cria novo tópico | Obrigatório |
| PUT | `/topicos/{id}` | Atualiza tópico | Obrigatório (apenas dono) |
| DELETE | `/topicos/{id}` | Remove tópico | Obrigatório (apenas dono) |

## 🏗️ Estrutura do Projeto

```
forumhub/
├── src/
│   └── main/
│       ├── java/com/forumhub/
│       │   ├── controllers/          # Controladores REST
│       │   ├── models/              # Entidades JPA
│       │   ├── repositories/        # Interfaces de repositório
│       │   ├── security/            # Configurações de segurança
│       │   └── ForumHubApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## 🔐 Fluxo de Autenticação

1. **Registro**: Usuário se cadastra com email e senha
2. **Login**: Autenticação gera token JWT válido por 2 horas
3. **Acesso**: Token é enviado no header `Authorization` das requisições
4. **Validação**: Spring Security valida o token antes de processar requisições

## 🧪 Testando a API

### Registro de Usuário
```bash
curl -X POST http://localhost:8080/auth/registro \
  -H "Content-Type: application/json" \
  -d '{"nome":"João Silva","email":"joao@email.com","senha":"123456"}'
```

### Login
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"joao@email.com","senha":"123456"}'
```

### Criar Tópico (com autenticação)
```bash
curl -X POST http://localhost:8080/topicos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <SEU_TOKEN_JWT>" \
  -d '{"titulo":"Dúvida Spring Boot","mensagem":"Como configurar JWT?","curso":{"id":1}}'
```

## 🗺️ Roadmap 

####  Ideias que desejo implementar no futuro quando. 

### Versão 1.0 (Atual)
- [x] Sistema básico de autenticação
- [x] CRUD de tópicos
- [x] Relacionamento usuário-tópico-curso
- [x] API REST funcional

### Versão 1.1 
- [ ] Sistema de autorização por roles
- [ ] Validação de propriedade (apenas dono modifica)
- [ ] Melhor tratamento de erros
- [ ] Testes unitários e de integração

### Versão 1.2
- [ ] Sistema de respostas/comentários
- [ ] Endpoints para estatísticas básicas
- [ ] Paginação de resultados

## 🤝 Contribuindo

Quer contribuir com o Fórum Hub? Seguimos estes passos:

1. Faça um Fork do projeto
2. Crie uma Branch para sua Feature (`git checkout -b feature/AmazingFeature`)
3. Adicione suas mudanças (`git add .`)
4. Comite suas mudanças (`git commit -m 'Add some AmazingFeature'`)
5. Faça o Push da Branch (`git push origin feature/AmazingFeature`)
6. Abra um Pull Request

## 👨‍💻 Autor

* **Nota** *: Desenvolvido com ❤️ por Jefferson Alves, como parte do Challenge Back End da Alura e Oracle ONE (2025). Este projeto integra o desafio LiterAlura, com foco em boas práticas de programação, consumo de APIs e aplicação de arquitetura limpa.*
---

## 🙌 Agradecimentos

- Equipe Alura pelo desafio inspirador
- Comunidade Java pelo suporte contínuo
- Todos os contribuidores que ajudaram a melhorar este projeto

---

<div align="center">

***⭐️ Não esqueça de deixar uma estrela no repositório se este projeto te ajudou!⭐️***
</div>
---

##### Nota: Algumas funcionalidades mencionadas no roadmap foram ideias que tive durante o desenvolvimento do projeto; não é certo que darei continuidade a todas. Sinta-se à vontade para implementá-las no seu projeto. Contribuições são bem-vindas!
























