package br.infnet.tp2.exercicio3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Habilita o Mockito
class OrderServiceTest {

    @Mock // Cria um objeto simulado (falso)
    private PaymentProcessor paymentProcessor;

    @InjectMocks // Injeta o mock dentro do OrderService
    private OrderService orderService;

    @Test
    void deveConfirmarPedidoQuandoPagamentoAprovado() {
        double valor = 100.00;

        // Configura o comportamento do Mock: Quando chamar, retorne true
        when(paymentProcessor.processPayment(valor)).thenReturn(true);

        boolean resultado = orderService.processOrder(valor);

        // Verifica o resultado
        assertTrue(resultado, "O pedido deve ser confirmado.");

        // Verifica se o método do mock foi chamado exatamente uma vez
        verify(paymentProcessor, times(1)).processPayment(valor);
    }

    @Test
    void deveRecusarPedidoQuandoPagamentoRejeitado() {
        double valor = 5000.00;

        // Configura o comportamento do Mock: Quando chamar, retorne false
        when(paymentProcessor.processPayment(valor)).thenReturn(false);

        boolean resultado = orderService.processOrder(valor);

        // Verifica o resultado
        assertFalse(resultado, "O pedido deve ser recusado.");

        // Verifica se o mock foi chamado
        verify(paymentProcessor, times(1)).processPayment(valor);
    }
}
