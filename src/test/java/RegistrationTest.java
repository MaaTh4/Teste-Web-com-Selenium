import org.example.pages.AccountPage;
import org.example.pages.HomePage;
import org.example.pages.SignupLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class RegistrationTest extends BaseTest {

    @Test
    public void testRegisterNewUser() {
        HomePage home = new HomePage();
        home.goToHome();
        home.clickSignupLogin();

        SignupLoginPage signup = new SignupLoginPage();

        // gerar e-mail único
        String uniqueEmail = "testuser_" + System.currentTimeMillis() + "@example.com";
        String name = "Test User";

        // iniciar cadastro
        signup.signupNewUser(name, uniqueEmail);

        // preencher formulário de cadastro
        signup.fillAccountInformation(
                "Password123",    // senha
                "1",              // dia
                "1",              // mês
                "1990",           // ano
                "Test",           // primeiro nome
                "User",           // sobrenome
                "Company",        // empresa
                "Street 1",       // endereço
                "United States",  // país
                "State",          // estado
                "City",           // cidade
                "12345",          // CEP
                "11999999999"     // celular
        );

        // verificar se conta foi criada
        Assert.assertTrue(signup.isAccountCreated(), "Account should be created");

        // continuar depois da criação
        signup.clickContinueAfterAccountCreation();

        // validar se usuário está logado
        AccountPage account = new AccountPage();
        Assert.assertTrue(account.isUserLoggedIn(), "User should be logged in after account creation");

        // logout para limpar sessão
        account.logout();
    }
}