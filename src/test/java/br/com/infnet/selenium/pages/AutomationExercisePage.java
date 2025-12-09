package br.com.infnet.selenium.pages;

import br.com.infnet.selenium.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AutomationExercisePage extends BasePage {
    private static final String URL = "https://automationexercise.com";

    private final static By signUpLink = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a");
    private final static By nameInput = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]");
    private final static By emailInput = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]");
    private final static By signUpButton = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button");

    private final static By title = By.className("radio");
    private final static By passwordInput = By.id("password");

    private final static By dayOfBirth = By.id("days");
    private final static By monthOfBirth = By.id("months");
    private final static By yearOfBirth = By.id("years");

    private final static By firstNameInput = By.id("first_name");
    private final static By lastNameInput = By.id("last_name");
    private final static By companyInput = By.id("company");
    private final static By address1Input = By.id("address1");
    private final static By address2Input = By.id("address2");
    private final static By countrySelect = By.id("country");
    private final static By stateInput = By.id("state");
    private final static By cityInput = By.id("city");
    private final static By zipcodeInput = By.id("zipcode");
    private final static By mobileNumberInput = By.id("mobile_number");
    private final static By createAccountButton = By.xpath("//*[@id=\"form\"]/div/div/div/div/form/button");
    private final static By resultMessage = By.xpath("//*[@id=\"form\"]/div/div/div/p[1]");

    private final static By loginEmail = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[2]");
    private final static By loginPassword = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[3]");
    private final static By loginButton = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button");
    private final static By invalidLoginMessage = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/p");

    public AutomationExercisePage(WebDriver driver) {
        super(driver);
    }

    public AutomationExercisePage abrir() {
        driver.get(URL);
        return this;
    }

    public AutomationExercisePage clicarSignUp() {
        click(signUpLink);
        return this;
    }

    public AutomationExercisePage preencherNomeDaConta(String nome) {
        type(nameInput, nome);
        return this;
    }

    public AutomationExercisePage preencherEmailDaConta(String email) {
        type(emailInput, email);
        return this;
    }

    public AutomationExercisePage clicarSignUpButton() {
        click(signUpButton);
        return this;
    }

    public AutomationExercisePage escolherTitle(int index) {
        click($$(title).get(index));
        return this;
    }

    public AutomationExercisePage preencherSenha(String senha) {
        type(passwordInput, senha);
        return this;
    }

    public AutomationExercisePage escolherDataNascimento(int data) {
        new Select($(dayOfBirth)).selectByVisibleText(String.valueOf(data));
        return this;
    }

    public AutomationExercisePage escolherMesNacimento(String mes) {
        new Select($(monthOfBirth)).selectByVisibleText(mes);
        return this;
    }

    public AutomationExercisePage escolherAnoNacimento(int ano) {
        new Select($(yearOfBirth)).selectByVisibleText(String.valueOf(ano));
        return this;
    }

    public AutomationExercisePage preencherPrimeiroNome(String nome) {
        type(firstNameInput, nome);
        return this;
    }

    public AutomationExercisePage preencherSobrenome(String nome) {
        type(lastNameInput, nome);
        return this;
    }

    public AutomationExercisePage preencherNomeDaEmpresa(String empresaNome) {
        type(companyInput, empresaNome);
        return this;
    }

    public AutomationExercisePage preencherEndereco1(String endereco) {
        type(address1Input, endereco);
        return this;
    }

    public AutomationExercisePage preencherEndereco2(String endereco) {
        type(address2Input, endereco);
        return this;
    }

    public AutomationExercisePage escolherPais(String pais) {
        new Select($(countrySelect)).selectByVisibleText(pais);
        return this;
    }

    public AutomationExercisePage preencherEstado(String estado) {
        type(stateInput, estado);
        return this;
    }

    public AutomationExercisePage preencherCidade(String cidade) {
        type(cityInput, cidade);
        return this;
    }

    public AutomationExercisePage preencherCep(String cep) {
        type(zipcodeInput, cep);
        return this;
    }

    public AutomationExercisePage preencherTelefone(String telefone) {
        type(mobileNumberInput, telefone);
        return this;
    }

    public AutomationExercisePage clicarCriarConta() {
        click(createAccountButton);
        return this;
    }

    public String getResultMessage() {
        return $(resultMessage).getText();
    }

    public AutomationExercisePage preencherLoginEmail(String email) {
        type(loginEmail, email);
        return this;
    }

    public AutomationExercisePage preencherLoginPassword(String password) {
        type(loginPassword, password);
        return this;
    }

    public AutomationExercisePage clicarLoginButton() {
        click(loginButton);
        return this;
    }

    public String getInvalidLoginMessage() {
        return $(invalidLoginMessage).getText();
    }
}
