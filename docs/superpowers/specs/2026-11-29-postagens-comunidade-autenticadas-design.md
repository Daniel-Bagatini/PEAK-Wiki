# Design: Postagens da Comunidade só para usuários conectados

## Intenção
Permitir criar publicações somente a contas autenticadas e atribuir cada publicação ao nome da conta, sem aceitar um apelido arbitrário enviado pelo formulário.

## Abordagens
- **Usar a sessão existente (escolhida):** proteger a abertura e o envio do formulário no `ComunidadeController`, aproveitar `usuarioLogadoId`/`usuarioLogadoNome` e manter o login atual. É a menor mudança e protege também contra POSTs diretos.
- **Migrar para Spring Security:** oferece autorização centralizada, mas exige refatorar o login e amplia o impacto para outras rotas.
- **Alterar só a interface:** esconder o campo ou os links não bloqueia requisições diretas e não é seguro.

## Comportamento e limites
- Visitantes que tentarem abrir ou enviar uma postagem serão encaminhados ao login; após autenticar, voltarão ao formulário. O conteúdo de um POST não autenticado não será armazenado.
- Usuários autenticados verão o próprio nome, com o `@` usado atualmente, como texto não editável. O servidor também obterá a autoria da sessão, ignorando qualquer `autor` enviado pelo cliente.
- Preservar os 50 caracteres permitidos no cadastro e ampliar a capacidade do autor da postagem para 51 caracteres, incluindo `@`.
- A página da Comunidade continuará pública. Reações e exclusão de postagens permanecem fora deste escopo.
