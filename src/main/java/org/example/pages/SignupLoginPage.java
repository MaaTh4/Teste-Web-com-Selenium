package org.example.pages;

import org.example.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class SignupLoginPage extends BasePage {
    // Signup
    private final By signupName = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");

    // Account creation form
    private final By genderMr = By.id("id_gender1");
    private final By password = By.id("password");
    private final By days = By.id("days");
    private final By months = By.id("months");
    private final By years = By.id("years");
    private final By newsletter = By.id("newsletter");
    private final By offers = By.id("optin");

    private final By firstName = By.cssSelector("input[data-qa='first_name']");
    private final By lastName = By.cssSelector("input[data-qa='last_name']");
    private final By company = By.cssSelector("input[data-qa='company']");
    private final By address = By.cssSelector("input[data-qa='address']");
    private final By country = By.id("country");
    private final By state = By.cssSelector("input[data-qa='state']");
    private final By city = By.cssSelector("input[data-qa='city']");
    private final By zipcode = By.cssSelector("input[data-qa='zipcode']");
    private final By mobileNumber = By.cssSelector("input[data-qa='mobile_number']");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    private final By accountCreatedMessage = By.xpath("//b[contains(text(),'Account Created')]");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    // Login
    private final By loginEmail = By.cssSelector("input[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");

    private final By loggedInAs = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By loginErrorMessage = By.xpath("//p[contains(text(),'Your email or password is incorrect')]");

    // --- Actions ---

    public void signupNewUser(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupButton);
    }

    public void fillAccountInformation(String pwd, String dayValue, String monthValue, String yearValue,
                                       String fName, String lName, String comp, String addr, String countryValue,
                                       String st, String cty, String zip, String mobile) {
        click(genderMr);
        type(password, pwd);
        selectByValue(days, dayValue);
        selectByValue(months, monthValue);
        selectByValue(years, yearValue);
        // preferences
        try { click(newsletter); } catch (Exception ignored) {}
        try { click(offers); } catch (Exception ignored) {}

        type(firstName, fName);
        type(lastName, lName);
        type(company, comp);
        type(address, addr);

        // country select may fail by value depending on site; try both
        try {
            selectByValue(country, countryValue);
        } catch (Exception e) {
            // fallback: try to select by visible text via JS if needed
            try {
                WebElement c = driver.findElement(country);
                ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", c, countryValue);
            } catch (Exception ignored) {}
        }

        type(state, st);
        type(city, cty);
        type(zipcode, zip);
        type(mobileNumber, mobile);

        click(createAccountButton);
    }

    public boolean isAccountCreated() {
        try {
            waitVisible(accountCreatedMessage);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickContinueAfterAccountCreation() {
        try {
            click(continueButton);
        } catch (Exception e) {
            // fallback to JS click if normal click fails (ads/overlays sometimes bloqueiam)
            try {
                WebElement el = driver.findElement(continueButton);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
            } catch (Exception ex) {
                // último recurso: ignore — o teste pode navegar manualmente
            }
        }
    }

    public void loginExistingUser(String email, String pwd) {
        type(loginEmail, email);
        type(loginPassword, pwd);
        click(loginButton);
    }

    public boolean isLoggedInAs(String name) {
        // If name empty, just check presence of the logged-in element
        try {
            if (name == null || name.trim().isEmpty()) {
                return isElementPresent(loggedInAs);
            } else {
                By specific = By.xpath("//a[contains(text(),'Logged in as') and contains(text(),'" + name + "')]");
                waitVisible(specific);
                return true;
            }
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginErrorDisplayed() {
        return isElementPresent(loginErrorMessage);
    }
}