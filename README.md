# 📊 Gerenciador de Projetos Corporativos

Sistema de gestão de projetos, subprojetos, cronogramas, entregas e controle de materiais e permissões de acesso, desenvolvido com **Java 21**, **Spring Boot 3**, **Spring Data JPA**, banco em memória **H2** e dashboard web integrado.

---

## 🎯 Principais Funcionalidades

- 📁 **Gestão Completa de Projetos e Subprojetos**:
  - Cadastro, listagem, atualização e controle de status de múltiplos projetos simultâneos.
  - Subdivisão em subprojetos com prazos e entregas associadas.
- ⏱️ **Acompanhamento de Cronogramas e Entregas**:
  - Monitoramento de etapas (planejamento, execução, revisão, concluído).
  - Registro de entregas com validação de datas e status de cronograma via DTOs dedicados.
- 📦 **Gestão de Materiais e Recursos**:
  - Alocação e controle de estoque de insumos e materiais vinculados a cada projeto.
- 🔒 **Controle de Acessos e Usuários**:
  - Perfis de usuário com diferentes níveis de acesso (`NivelAcesso`).
- 🖥️ **Interface Web Intuitiva**:
  - Dashboard em HTML5 / CSS3 / JavaScript consumindo a API REST.
  - Visualização rápida dos projetos ativos e filtros interativos.

---

## 🛠️ Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5+**
- **Spring Data JPA & Hibernate**
- **Spring Web (MVC / REST API)**
- **H2 Database** (Banco relacional em memória com console de administração)
- **Maven Wrapper (`mvnw`)**
- **Frontend Vanilla (HTML5, CSS3, JavaScript Fetch API)**

---

## 🚀 Como Executar

### 1. Pré-requisitos
- JDK **21** ou superior instalado e configurado no `JAVA_HOME`.
- Git instalado.

### 2. Clonar o Repositório
```bash
git clone https://github.com/jhanrasa/Gerenciador-de-projetos.git
cd Gerenciador-de-projetos
```

### 3. Iniciar o Backend Spring Boot
Acesse o diretório do projeto Spring Boot e execute pelo wrapper do Maven:
```bash
cd gerenciadorprojetos

# No Windows:
.\mvnw.cmd spring-boot:run

# No Linux/Mac:
./mvnw spring-boot:run
```
O servidor backend estará ativo em: `http://localhost:8080`  
Console H2 disponível em: `http://localhost:8080/h2-console`

### 4. Acessar a Interface Web
Abra o arquivo `index.html` na raiz do projeto diretamente no seu navegador, ou utilize uma extensão como Live Server.

---

## 📂 Estrutura do Projeto

```
Gerenciador-de-projetos/
├── gerenciadorprojetos/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/seugerenciador/gerenciadorprojetos/
│   │   │   │   ├── Controller/        # Endpoints REST (ProjetoController, etc.)
│   │   │   │   ├── DTO/               # Data Transfer Objects e Enums
│   │   │   │   ├── Model/             # Entidades JPA (Projeto, Subprojeto, Usuario, etc.)
│   │   │   │   ├── Repository/        # Interfaces Spring Data JPA
│   │   │   │   └── services/          # Regras de negócio (Cronograma, Entrega, Projeto)
│   │   │   └── resources/
│   │   │       └── application.properties # Parâmetros do Spring e banco H2
│   │   └── test/                      # Testes unitários e de integração
│   ├── pom.xml                        # Configurações de dependências do Maven
│   └── mvnw / mvnw.cmd                # Maven Wrapper executável
├── index.html                         # Interface gráfica da aplicação
├── .gitignore                         # Regras de exclusão de artefatos de build
└── README.md                          # Documentação do projeto
```

---

## 📄 Licença
Distribuído sob a licença MIT.
