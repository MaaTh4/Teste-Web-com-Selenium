package org.example.pages;

import org.example.base.BasePage;
import org.openqa.selenium.By;


public class HomePage extends BasePage {
    private final String URL = "https://automationexercise.com";
    private final By signupLoginLink = By.linkText("Signup / Login");


    public HomePage goToHome() {
        driver.get(URL);
        return this;
    }


    public void clickSignupLogin() {
        click(signupLoginLink);
    }
}
