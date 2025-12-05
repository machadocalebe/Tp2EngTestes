# Exercício 1: Conceituação de Testes Baseados em Propriedades

**Definição:**
Testes Baseados em Propriedades (Property-Based Testing - PBT) são uma abordagem de teste de software onde, em vez de escrever casos de teste específicos (ex: "entrada 2 deve retornar 4"), o desenvolvedor define **propriedades** ou **regras gerais** que o sistema deve sempre obedecer, independentemente da entrada (ex: "para qualquer número inteiro positivo, o dobro dele deve ser maior que ele mesmo"). O framework de teste (como o Jqwik) então gera automaticamente centenas ou milhares de entradas aleatórias para tentar "quebrar" essa regra.

**Principais Vantagens:**
1.  **Cobertura de Casos de Borda:** Enquanto testes manuais testam o "caminho feliz" (números simples como 1, 10), o PBT gera automaticamente casos extremos (números negativos gigantes, zero, nulos, strings vazias, caracteres especiais) que frequentemente revelam bugs não previstos.
2.  **Redução de Viés Humano:** O desenvolvedor tende a testar o que ele espera que funcione. O gerador aleatório não tem esse viés e explora caminhos do código que o programador esqueceu.
3.  **Documentação Viva:** As propriedades descrevem o comportamento invariável do sistema ("a lista ordenada nunca deve diminuir de tamanho"), servindo como uma documentação de alto nível das regras de negócio.

**Exemplo Prático:**
Imagine uma função `List<String> ordenar(List<String> input)`.
* *Teste Tradicional:* Enviamos `["C", "A", "B"]` e esperamos `["A", "B", "C"]`.
* *Teste de Propriedade:* Definimos que "Para qualquer lista de Strings gerada aleatoriamente:
    1. O tamanho da lista de saída deve ser igual ao da entrada.
    2. Todos os elementos da entrada devem estar presentes na saída.
    3. Para qualquer índice `i`, o elemento em `i` deve ser menor ou igual ao elemento em `i+1`."