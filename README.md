# PEAK Wiki

Wiki em português sobre o jogo **PEAK**, com um fórum de comunidade onde os jogadores publicam e reagem a postagens. Feito como trabalho da disciplina de Web do 4º semestre de **Análise e Desenvolvimento de Sistemas** no IFRS, Campus Osório.

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=flat&logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=flat&logo=thymeleaf&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat&logo=postgresql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap_5-7952B3?style=flat&logo=bootstrap&logoColor=white)

![Página inicial da PEAK Wiki](docs/inicio.jpg)

## Funcionalidades

- **Biomas:** uma página para cada bioma do jogo, com características, perigos, comidas e locais secretos.
- **Catálogos de itens:** comidas e equipamentos do jogo.
- **Insígnias:** lista das insígnias e de como conquistá-las.
- **Contas de usuário:** cadastro e login com sessão.
- **Comunidade:**
  - postagens com texto e imagem, reduzida no navegador antes do envio e validada no servidor;
  - botões de curtir e descurtir;
  - só o autor de uma postagem pode apagá-la.

| Página de bioma | Comunidade |
| :---: | :---: |
| ![Página do bioma Mesa](docs/bioma.jpg) | ![Fórum da comunidade](docs/comunidade.jpg) |

## Tecnologias

| Camada | Tecnologias |
| :--- | :--- |
| **Backend** | Java 25, Spring Boot 4 (Web MVC, Data JPA, Validation, Actuator) |
| **Frontend** | Thymeleaf, Bootstrap 5.3, HTML, CSS e JavaScript |
| **Banco de dados** | PostgreSQL (hospedado no Neon) e H2 em memória nos testes |
| **Build e testes** | Maven e JUnit (74 testes automatizados) |

## Estrutura

```
src/main/java/Trabalho/Web/     controllers, entidades JPA e repositórios
src/main/resources/templates/   páginas Thymeleaf (cabeçalho e rodapé em fragments/)
src/main/resources/static/      CSS, JavaScript e imagens
src/test/java/Trabalho/Web/     testes automatizados
```

## Como executar

**Pré-requisitos:** JDK 25 ou mais recente e um banco PostgreSQL.

1. Crie um arquivo `.env` na raiz do projeto com os dados do seu banco (há um modelo em [`.env.example`](.env.example)):

   ```properties
   DB_URL=jdbc:postgresql://localhost:5432/peak
   DB_USER=postgres
   DB_PASSWORD=sua-senha
   ```

2. Inicie o site:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

3. Abra http://localhost:8080.

As tabelas são criadas automaticamente na primeira execução.

### Testes

```powershell
.\mvnw.cmd test
```

Os testes usam um banco H2 em memória e não precisam do PostgreSQL.

## Equipe

- **Daniel da Silva Bagatini** · [@Daniel-Bagatini](https://github.com/Daniel-Bagatini)
- **Henrique D Royth Marcarini** · [@Henry0064bits](https://github.com/Henry0064bits)
- **Luiz Guilherme da Cunha Borba** · [@LouisBorba](https://github.com/LouisBorba)
- **Róger Dos Santos** · [@rogwerz](https://github.com/rogwerz)

---

<sub>Projeto de fãs, feito para fins acadêmicos e sem fins comerciais. PEAK, seus nomes e suas imagens pertencem aos desenvolvedores do jogo.</sub>
