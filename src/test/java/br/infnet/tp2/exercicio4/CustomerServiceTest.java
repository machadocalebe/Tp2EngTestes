package br.infnet.tp2.exercicio4;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private final CustomerService service = new CustomerService();

    // --- 1. Teste de Cadastro com Valor Limite (Idade) ---

    @Test
    @DisplayName("Limite Inferior: Deve aceitar 18 anos")
    void deveAceitarIdadeMinima() {
        Customer c = new Customer(1, "Ana", "ana@email.com", 18, true);
        assertTrue(service.registerCustomer(c));
    }

    @Test
    @DisplayName("Limite Inferior Inválido: Não deve aceitar 17 anos")
    void naoDeveAceitarMenorDeIdade() {
        Customer c = new Customer(1, "Ana", "ana@email.com", 17, true);
        assertFalse(service.registerCustomer(c));
    }

    @Test
    @DisplayName("Limite Superior: Deve aceitar 99 anos")
    void deveAceitarIdadeMaxima() {
        Customer c = new Customer(1, "Ana", "ana@email.com", 99, true);
        assertTrue(service.registerCustomer(c));
    }

    @Test
    @DisplayName("Limite Superior Inválido: Não deve aceitar 100 anos")
    void naoDeveAceitarIdadeInvalidaAcima() {
        Customer c = new Customer(1, "Ana", "ana@email.com", 100, true);
        assertFalse(service.registerCustomer(c));
    }

    // --- 2. Teste de Atualização (Partição Ativo/Inativo) ---

    @Test
    @DisplayName("Deve permitir atualizar cliente ATIVO")
    void deveAtualizarClienteAtivo() {
        Customer c = new Customer(1, "Bob", "bob@email.com", 30, true);
        boolean sucesso = service.updateCustomer(c, "Bob Jr", "bobjr@email.com", 31);

        assertTrue(sucesso);
        assertEquals("Bob Jr", c.getName());
    }

    @Test
    @DisplayName("Não deve permitir atualizar cliente INATIVO")
    void naoDeveAtualizarClienteInativo() {
        Customer c = new Customer(1, "Bob", "bob@email.com", 30, false);
        boolean sucesso = service.updateCustomer(c, "Bob Jr", "bobjr@email.com", 31);

        assertFalse(sucesso);
        assertEquals("Bob", c.getName()); // Nome não deve ter mudado
    }

    // --- 3. Teste de Exclusão (Partição Ativo/Inativo) ---

    @Test
    void deveExcluirClienteAtivo() {
        Customer c = new Customer(1, "Carlos", "carlos@email.com", 40, true);
        assertTrue(service.deleteCustomer(c));
    }

    @Test
    void naoDeveExcluirClienteInativo() {
        Customer c = new Customer(1, "Carlos", "carlos@email.com", 40, false);
        assertFalse(service.deleteCustomer(c));
    }

    // --- 4. Validação de E-mail (Partição de Equivalência) ---

    @Test
    @DisplayName("Deve aceitar e-mail válido")
    void deveAceitarEmailValido() {
        Customer c = new Customer(1, "User", "user@domain.com", 25, true);
        assertTrue(service.registerCustomer(c));
    }

    @ParameterizedTest
    @ValueSource(strings = {"userdomain.com", "user@domain", "user@.com", "@domain.com"})
    @DisplayName("Deve rejeitar formatos de e-mail inválidos")
    void deveRejeitarEmailsInvalidos(String emailInvalido) {
        Customer c = new Customer(1, "User", emailInvalido, 25, true);
        assertFalse(service.registerCustomer(c), "Deveria rejeitar: " + emailInvalido);
    }

    // --- 5. Teste de Cadastro Completo ---

    @Test
    @DisplayName("Cadastro Completo: Caminho Feliz")
    void cadastroCompletoComSucesso() {
        Customer c = new Customer(10, "Final User", "final@test.com", 50, true);

        // Verifica se todas as regras passam juntas
        boolean resultado = service.registerCustomer(c);

        assertTrue(resultado);
    }
}
