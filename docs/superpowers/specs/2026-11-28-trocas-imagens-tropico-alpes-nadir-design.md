# Trocas de imagens nos biomas Trópico, Alpes e Nadir

- **Intenção:** alinhar as imagens de perigos e estruturas à disposição pedida nas três páginas.
- **Objetivo:** reatribuir referências de imagem em `Biomes.java`; remover somente o perigo `Plantas perigosas` do Trópico, conforme esclarecido pelo usuário.
- **Não objetivos:** não mudar títulos, descrições, efeitos, ordem dos cards restantes nem mover/renomear arquivos.
- **Abordagens:** reatribuir caminhos nos dados existentes (escolhida por manter a estrutura e afetar somente as páginas indicadas); reordenar cards (descartada porque altera a sequência); mover/duplicar arquivos (descartada por risco de afetar outros usos).
- **Trópico:** Tubos de lava recebe a imagem de Plantas perigosas; Hera venenosa recebe a imagem de Tubos de lava; Espinhos gigantes recebe a imagem de Hera venenosa; Vagens venenosas recebe a imagem de Espinhos gigantes; Monstera e Cogumelo-bomba venenoso trocam suas imagens atuais; remover o card Plantas perigosas. Vagens venenosas permanece.
- **Alpes:** ciclo de imagens: Vagens de luz → Tempestade de neve → Pedras de gelo → Gêiser → Pingentes de gelo → Vagens de luz.
- **Nadir:** trocar entre si as imagens de Almas Perdidas e da estrutura Falsa Costa.
- **Validação:** testes MVC verificam associações de imagem e títulos nos três biomas, a troca Monstera/Cogumelo-bomba venenoso e a remoção do card do Trópico; executar a suíte completa.
