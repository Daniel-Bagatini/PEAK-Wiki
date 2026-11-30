# Exclusão pelo dono da postagem Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Restringir a exclusão de cada postagem à conta que a publicou.

**Architecture:** Persistir um ID de dono opcional em `Postagem`, preenchido a partir da sessão autenticada. O controller valida esse ID na requisição de exclusão, e o fragmento Thymeleaf só renderiza a opção para o dono.

**Tech Stack:** Java 25, Spring Boot 4, Thymeleaf, JPA, JUnit 5, MockMvc.

**Spec:** `docs/superpowers/specs/2026-11-30-proprietario-postagens-comunidade-design.md`

## Global Constraints

- Autorizar a exclusão no servidor; esconder o controle na interface não é suficiente.
- Posts existentes e de demonstração ficam sem dono e não podem ser apagados por usuários.
- Manter a exclusão em cascata da imagem enviada junto com o post.
- Não alterar curtidas, cadastro, login ou o layout dos cards além da visibilidade da opção de apagar.

## Review Focus

- POST direto de outra conta não pode apagar; cobrir em `naoApagaPostagemQuandoUsuarioDiferenteTenta`.
- POST direto sem sessão não pode apagar; cobrir em `visitanteNaoApagaPostagem`.
- Contas com o mesmo nome visível continuam distintas; usar o mesmo nome e IDs diferentes no teste de outra conta.
- Posts de demonstração sem dono não podem ser apagados; cobrir em `postagemAntigaSemDonoNaoPodeSerApagada`.
- Negar exclusão não pode remover uma imagem nem informar sucesso; verificar no teste de imagem e nas tentativas negadas.

---

### Task 1: Persistir e validar o dono da postagem

**Files:**
- Modify: `src/main/java/Trabalho/Web/Postagem.java`
- Modify: `src/main/java/Trabalho/Web/ComunidadeController.java`
- Modify: `src/main/resources/templates/fragments/postagem.html`
- Test: `src/test/java/Trabalho/Web/ComunidadeTests.java`

**Interfaces:**
- `Postagem` expõe `Long getDonoId()` e `void setDonoId(Long donoId)`; o campo é nullable para posts legados/de demonstração.
- O controller lê o ID `Long` da sessão `usuarioLogadoId`, armazena-o ao publicar e só apaga quando igual a `postagem.getDonoId()`.
- O fragmento recebe a sessão existente e renderiza a opção de apagar somente quando o ID autenticado coincide com `post.donoId`.

- [x] **Step 1: Escrever testes de propriedade e apresentação**

Adicionar testes para confirmar que a publicação recebe o ID da sessão, que o controle de apagar só aparece para esse ID, e que um post sem dono não exibe esse controle.

- [x] **Step 2: Rodar os testes novos e confirmar falha**

Run: `.\mvnw.cmd -Dtest=ComunidadeTests test`
Expected: FAIL porque `Postagem` ainda não persiste o dono e a interface não restringe a opção.

- [x] **Step 3: Escrever testes de autorização do endpoint**

Adicionar testes para o dono apagar, outra conta com o mesmo nome visível ser negada, visitante ser negado e post sem dono permanecer intacto. Atualizar o teste de exclusão da imagem para autenticar como dono.

- [x] **Step 4: Rodar os testes de autorização e confirmar falha**

Run: `.\mvnw.cmd -Dtest=ComunidadeTests test`
Expected: FAIL porque o endpoint atualmente apaga sem conferir sessão ou propriedade.

- [x] **Step 5: Implementar a propriedade e aplicar a autorização**

Adicionar `donoId` nullable à entidade; ao publicar, preenchê-lo com o ID `Long` da sessão autenticada. No método de exclusão, receber `HttpSession`, localizar a postagem e apagá-la/adicionar o flash `apagada` somente se o dono corresponder. Para visitante, outro dono e post ausente, redirecionar ao feed sem flash de sucesso. Condicionar o dropdown de apagar no fragmento ao mesmo ID de dono.

- [x] **Step 6: Rodar os testes focados**

Run: `.\mvnw.cmd -Dtest=ComunidadeTests test`
Expected: PASS, incluindo a exclusão pelo dono e a negação sem exclusão para todos os demais casos.

- [x] **Step 7: Rodar a suíte completa**

Run: `.\mvnw.cmd test`
Expected: BUILD SUCCESS, sem falhas ou erros.
