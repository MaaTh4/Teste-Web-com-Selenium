import org.example.pages.HomePage;
import org.example.pages.SignupLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest {
    @Test
    public void testLoginWithValidCredentials() {
// NOTE: This test assumes a user already exists. You can reuse the RegistrationTest to create a user
// or hardcode credentials here for a test account.


        String email = System.getProperty("test.user.email", "existing_user@example.com");
        String password = System.getProperty("test.user.password", "Password123");


        HomePage home = new HomePage();
        home.goToHome();
        home.clickSignupLogin();


        SignupLoginPage loginPage = new SignupLoginPage();
        loginPage.loginExistingUser(email, password);


        Assert.assertTrue(loginPage.isLoggedInAs(""), "User should be logged in with valid credentials");
    }
}