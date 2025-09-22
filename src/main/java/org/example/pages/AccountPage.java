package org.example.pages;

import org.example.base.BasePage;
import org.openqa.selenium.By;


public class AccountPage extends BasePage {
    private final By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By logoutLink = By.linkText("Logout");


    public boolean isUserLoggedIn() {
        return isElementPresent(loggedInText);
    }


    public void logout() {
        click(logoutLink);
    }
}
