import org.example.pages.HomePage;
import org.example.pages.SignupLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class InvalidLoginTest extends BaseTest {
    @Test
    public void testLoginWithInvalidCredentials() {
        HomePage home = new HomePage();
        home.goToHome();
        home.clickSignupLogin();


        SignupLoginPage loginPage = new SignupLoginPage();
        loginPage.loginExistingUser("invalid@example.com", "wrongPassword");


        Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Appropriate error message should be displayed for invalid login");
    }
}