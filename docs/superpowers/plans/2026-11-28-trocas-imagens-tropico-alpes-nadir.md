# Trocas de imagens nos biomas Trópico, Alpes e Nadir Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Atualizar as imagens dos perigos/estruturas solicitados e remover apenas o card Plantas perigosas do Trópico.

**Architecture:** Manter os dados centralizados em `Biomes.java`, reatribuindo somente os caminhos de imagem das entradas existentes e removendo a entrada do perigo excluído. Cobrir o HTML renderizado com testes MVC em `WebApplicationTests.java`.

**Tech Stack:** Java 25, Spring Boot 4.1.2, Thymeleaf, JUnit 5, MockMvc.

**Spec:** `docs/superpowers/specs/2026-11-28-trocas-imagens-tropico-alpes-nadir-design.md`

## Global Constraints

- Preservar títulos, descrições, efeitos, a ordem dos cards restantes e os arquivos de imagem existentes.
- Não alterar `pom.xml` nem fazer commit.
- Nenhum outro requisito técnico global foi definido na especificação.

## Review Focus

- Não há entradas de usuário em tempo de execução; validar as associações exatas imagem/título, a permanência de Vagens venenosas e a ausência do card removido.
- Cobrir cada associação do Trópico, Alpes e Nadir nos testes MVC descritos abaixo.

---

### Task 1: Atualizar e validar associações de imagens dos biomas

**Files:**
- Modify: `src/main/java/Trabalho/Web/Biomes.java`
- Test: `src/test/java/Trabalho/Web/WebApplicationTests.java`

**Interfaces:**
- Consome: listas atuais de perigos e estruturas definidas em `Biomes.ALL`.
- Produz: mesmas páginas e dados, com as associações especificadas abaixo.

- [ ] **Step 1: Escrever testes MVC para as associações e remoção**

Em `WebApplicationTests.java`, criar testes seguindo o padrão de `rendersMesaHazardImagesInRequestedPositions`:

- `rendersRequestedTropicoHazardImagesAndRemovesDangerousPlants`: validar, dentro do mesmo `<article class="danger-row">`, Tubos de lava com `imgImage268.webp`, Hera venenosa com `imgImage265.webp`, Espinhos gigantes com `imgImage266.webp` e Vagens venenosas com `imgImage254.webp`; confirmar que “Plantas perigosas” não aparece e que “Vagens venenosas” continua presente.
- `rendersSwappedMonsteraAndPoisonousBombMushroomImages`: validar Monstera com `imgImage74.webp` e Cogumelo-bomba venenoso com `imgImage253.webp`, cada associação dentro do artigo correspondente.
- `rendersRequestedAlpesHazardImages`: validar Tempestade de neve com `imgImage293.webp`, Pedras de gelo com `imgImage253.webp`, Gêiser com `imgImage265.webp`, Pingentes de gelo com `imgImage294.webp` e Vagens de luz com `imgImage254.webp`.
- `rendersSwappedNadirImagesForSoulsAndFalseCoast`: validar Almas Perdidas com `/images/biome-pages/nadir/falsa-costa.webp` e Falsa Costa com `/images/biome-pages/nadir/almas-perdidas.webp`, cada associação dentro do artigo correspondente.

- [ ] **Step 2: Executar os testes novos e confirmar falha antes da implementação**

Run: `.\mvnw.cmd "-Dtest=WebApplicationTests#rendersRequestedTropicoHazardImagesAndRemovesDangerousPlants+rendersRequestedAlpesHazardImages+rendersSwappedNadirImagesForSoulsAndFalseCoast" test`

Expected: FAIL nas associações atuais e na presença do card Plantas perigosas, sem falha de compilação.

- [ ] **Step 3: Atualizar somente as entradas de imagem em `Biomes.java`**

No Trópico, atribuir às entradas indicadas os nomes de imagem dos testes, trocar as imagens de Monstera e Cogumelo-bomba venenoso e remover a entrada `hazard("Plantas perigosas", ...)`. Nos Alpes, aplicar o ciclo completo indicado nos testes. No Nadir, trocar os caminhos de `Almas Perdidas` e `Falsa Costa`. Preservar títulos, descrições, efeitos e ordem dos cards restantes.

- [ ] **Step 4: Executar os testes novos**

Run: `.\mvnw.cmd "-Dtest=WebApplicationTests#rendersRequestedTropicoHazardImagesAndRemovesDangerousPlants+rendersRequestedAlpesHazardImages+rendersSwappedNadirImagesForSoulsAndFalseCoast" test`

Expected: os três testes passam.

- [ ] **Step 5: Executar a suíte completa**

Run: `.\mvnw.cmd test`

Expected: suíte passa sem falhas. Se a declaração duplicada preexistente de `spring-boot-starter-actuator` em `pom.xml` impedir a execução, validar com uma cópia temporária do POM sem a declaração redundante, sem alterar o POM versionado, e registrar essa limitação.
