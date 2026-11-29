# Troca das imagens dos perigos da Mesa — Plano de implementação

> **Para agentes executores:** implementar as tarefas em ordem e seguir os passos de teste primeiro.

**Objetivo:** Rotacionar as imagens de Cactos, Capins do deserto, Tornado, Formiga-leão e Dinamite na página da Mesa, mantendo textos e ordem atuais.

**Arquitetura:** Atualizar somente os caminhos de imagem das cinco entradas `hazard` em `Biomes.java`. Um teste MVC valida que cada caminho renderizado continua associado ao título correto.

**Stack:** Java 25, Spring Boot, Thymeleaf, JUnit 6 e MockMvc.

**Especificação:** `docs/superpowers/specs/2026-11-28-troca-imagens-perigos-mesa-design.md`

## Restrições globais

- Alterar apenas a associação de imagem dos cinco perigos na página da Mesa.
- Preservar nomes, descrições, efeitos e ordem dos perigos.
- Não mover nem renomear os arquivos de imagem.
- Não criar commits sem pedido explícito do usuário.

## Foco de revisão

- Verificar cada imagem no artigo do perigo correto; o teste MVC cobre as cinco associações.
- Garantir que o ciclo não altere os dois perigos da Mesa que não participam: Sol e Escorpiões; coberto ao limitar o diff às cinco entradas nomeadas.

---

### Task 1: Rotacionar as imagens dos perigos da Mesa

**Arquivos:**
- Modificar: `src/main/java/Trabalho/Web/Biomes.java` — caminhos das cinco entradas Mesa.
- Modificar: `src/test/java/Trabalho/Web/WebApplicationTests.java` — teste MVC das associações.

**Interfaces:**
- Consome: caminho MVC `/biomas/mesa`; artigos `.danger-row` gerados pelo template existente.
- Produz: associações imagem → perigo:
  - Cactos → `imgImage220.webp` (imagem anterior de Dinamite).
  - Capins do deserto → `imgImage253.webp` (imagem anterior de Cactos).
  - Tornado → `imgImage254.webp` (imagem anterior de Capins do deserto).
  - Formiga-leão → `imgImage265.webp` (imagem anterior de Tornado).
  - Dinamite → `imgImage267.webp` (imagem anterior de Formiga-leão).

- [ ] **Passo 1: Escrever o teste de regressão**

Adicionar `rendersMesaHazardImagesInRequestedPositions` em `WebApplicationTests`. Fazer GET de `/biomas/mesa` e afirmar, dentro dos artigos `.danger-row`, as associações imagem/título listadas acima.

- [ ] **Passo 2: Executar o teste e confirmar falha**

Executar o teste focado via executor de testes do VS Code. Esperado: falha nas associações atuais.

- [ ] **Passo 3: Atualizar as referências das imagens**

Em `Biomes.java`, trocar apenas o terceiro argumento `image` das cinco entradas `hazard` indicadas; não mover as entradas nem alterar os outros argumentos.

- [ ] **Passo 4: Executar validação**

Executar o teste focado e depois `.\mvnw.cmd test`. Esperado: teste focado passa e suíte completa sem falhas.
