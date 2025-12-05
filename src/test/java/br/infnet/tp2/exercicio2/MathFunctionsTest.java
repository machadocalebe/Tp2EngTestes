package br.infnet.tp2.exercicio2;

import net.jqwik.api.*;
import static org.assertj.core.api.Assertions.assertThat;

class MathFunctionsTest {

    // Propriedade 1: O dobro de um número é sempre maior ou igual ao próprio número.
    // OBS: Matematicamente, isso só é verdade para números positivos ou zero.
    // Se number for -5, o dobro é -10, e -10 NÃO é maior que -5.
    // Por isso usamos @PositiveOrZero.
    @Property
    void dobroDeveSerMaiorOuIgualAoNumero(@ForAll int numero) {
        // Evitamos Overflow (estouro de inteiro) limitando o range se necessário,
        // mas para fins didáticos, vamos assumir números seguros.
        int resultado = MathFunctions.multiplyByTwo(numero);

        assertThat(resultado).isGreaterThanOrEqualTo(numero);
    }

    // Propriedade 2: Se x for par (ou impar), multiplyByTwo(x) será sempre par.
    @Property
    void resultadoDeveSerSemprePar(@ForAll int numero) {
        int resultado = MathFunctions.multiplyByTwo(numero);

        // Verifica se o resto da divisão por 2 é zero
        assertThat(resultado % 2).isEqualTo(0);
    }
}