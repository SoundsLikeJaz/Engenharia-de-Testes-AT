package br.com.infnet.selenium.test;

import br.com.infnet.selenium.core.BaseTest;
import br.com.infnet.selenium.pages.AutomationExercisePage;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AutomationExercisePageTest extends BaseTest {
    Faker faker = new Faker();

    @Test
    void deveCriarConta() {
        AutomationExercisePage exercise = new AutomationExercisePage(driver)
                .abrir()
                .clicarSignUp()
                .preencherNomeDaConta("Testando")
                .preencherEmailDaConta(gerarEmailFalso())
                .clicarSignUpButton()
                .escolherTitle(0)
                .preencherSenha("Senha12#")
                .escolherDataNascimento(25)
                .escolherMesNacimento("August")
                .escolherAnoNacimento(2004)
                .preencherPrimeiroNome("Fulano")
                .preencherSobrenome("D'Tal")
                .preencherNomeDaEmpresa("ACME Corp")
                .preencherEndereco1("Rua dos bobos")
                .preencherEndereco2("Número zero")
                .escolherPais("Canada")
                .preencherEstado("Ontario")
                .preencherCidade("Toronto")
                .preencherCep("999999")
                .preencherTelefone("(11) 555-5555")
                .clicarCriarConta();

        String result = exercise.getResultMessage();

        assertTrue(result.contains("successfully"));
    }

    @Test
    void loginDeveFalhar() {
        AutomationExercisePage exercise = new AutomationExercisePage(driver)
                .abrir()
                .clicarSignUp()
                .preencherLoginEmail(gerarEmailFalso())
                .preencherLoginPassword("Senha12#")
                .clicarLoginButton();

        String result = exercise.getInvalidLoginMessage();

        assertTrue(result.contains("incorrect"));
    }

    private String gerarEmailFalso() {
        return faker.internet().emailAddress(UUID.randomUUID().toString());
    }
}
