# 1.0.3

- Corrige o crash ao renderizar o Desneuralizer no JEI no NeoForge 26.3.
  O villager zumbi da prévia recebe um ID antes da renderização.

# 1.0.2

- Advanced Trader sem juros por padrão, com opções de demanda vanilla e aumento
  de uma esmeralda por dia de uso da oferta.
- A base dos blocos usa a textura do piso.

# 1.0.1

- Corrige o visual do Briber para usar o Incubator com piso de esmeralda e
  villager centralizado, tanto no mundo quanto no inventário.

# 1.0.0

- Receitas definitivas com painéis de vidro, blocos do Easy Villagers e os
  materiais especificados; Leveler usa Advanced Trader e Desneuralizer.
- Desneuralizer exige duas poções comuns de Fraqueza de 4:00 e maçã dourada.
- Desbloqueio das quatro receitas no livro de receitas.
- Caixas de vidro do Auto Trader com pisos de diamante, esmeralda e quartzo.
- Desneuralizer com aparência do Converter e zombie villager no lugar do zumbi.
- Renderização nativa de villagers/bancadas e orientação horizontal dos blocos.

# 0.4.1-dev

- Leveler sem pausa de 20 ticks: completa até uma tentativa por tick quando há
  insumos, estoque e espaço na saída.
- Até 64 negociações pagas por tick; tentativas maiores continuam no tick seguinte.
- Preserva o limite de 32 sorteios por tick do Advanced Trader e os tempos do
  Briber e Desneuralizer.

# 0.4.0-dev

- Shift + botão direito com mão principal vazia retira villager e depois bancada,
  inclusive com item na outra mão, usando a interação nativa do bloco.
- Leveler com múltiplos alvos exatos ou genéricos e seleção em diferentes níveis.
- Alvo genérico aceita qualquer variante/encantamento do item selecionado.
- OU aceita qualquer alvo; E exige todos no mesmo villager.
- Revisão/remoção individual, limpeza, salvamento de alvos e migração do alvo único.

# 0.3.0-dev

- Advanced Trader sorteia conjuntos completos de ofertas pelo caminho nativo do
  villager até encontrar o alvo. Mantém preço, ordem e ofertas acompanhantes.
- Negociação com fundo vanilla e poucos controles; busca inicial em janela separada.
- Desneuralizer com fila de quatro entradas e quatro saídas, igual ao Incubator.
- Briber compacto, somente villager, esmeraldas e progresso.
- Leveler com inventários de insumos/produtos, seleção do alvo e Iniciar/Pausar.
- Compras manuais desabilitadas nos três processadores, também no servidor.
- Fundos e elementos gráficos reutilizam recursos vanilla e do Easy Villagers.

# 0.2.0-dev

- Tela própria seguindo a negociação de villagers do Minecraft, com ofertas,
  pagamento, resultado, barra de XP e inventário do jogador.
- Slots reais para villager, profissão, entradas e saídas; resultado usa a
  transação vanilla, incluindo consumo, XP e estatísticas.
- Pesquisa na tela com autocomplete por item ou encantamento, sugestões
  clicáveis e navegação por teclado. Labels em português e inglês.
- Abas Inicial/Alvo e Estoque, seleção de nível e botões Iniciar/Pausar.
- Sincronização do catálogo e do estado com validação do menu, distância
  e revisão da lista no servidor. Um jogador por máquina durante a negociação.
- Corrige os metadados de recursos do Forge 1.20.1.
- Testes de servidor e de cliente gráfico para as três versões.
