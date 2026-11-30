# Design: Exclusão pelo dono da postagem

## Intenção
Impedir que uma conta apague publicações de outras pessoas na Comunidade.

## Abordagem escolhida
Salvar o ID da conta autenticada em cada nova postagem e conferir esse ID no servidor ao apagar. Comparar apenas o nome visível não é seguro, pois nomes não são únicos. Os posts existentes e de demonstração ficam sem dono e não podem ser apagados por usuários.

## Escopo e comportamento
- Mostrar a opção de apagar somente ao dono autenticado.
- Revalidar a propriedade no endpoint; ocultar o botão não substitui a autorização no servidor.
- Para tentativas sem sessão, com outro dono ou com post inexistente, voltar ao feed sem apagar nem indicar sucesso.
- Manter a exclusão da imagem associada quando o dono apagar seu post.
- Não alterar curtidas, cadastro, login ou a estrutura visual dos cards além da visibilidade da opção de apagar.

## Abordagens consideradas
- **ID da conta (escolhida):** identidade estável e autorização no servidor; requer uma coluna opcional, compatível com posts antigos.
- **Nome visível:** evita coluna nova, mas pode conceder acesso a contas diferentes com o mesmo nome; rejeitada por não ser segura.

## Verificação
Testes cobrirão exclusão pelo dono, tentativa por outra conta e por visitante, visibilidade condicional do controle e preservação dos posts/imagens em caso de negação.
