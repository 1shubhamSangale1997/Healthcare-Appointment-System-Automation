package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By email = By.id("loginEmail");
    private By password = By.id("loginPassword");
    private By role = By.id("loginRole");
    private By loginBtn = By.id("loginBtn");

    public void loginUser(String userEmail, String userPass, String userRole) {
        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).sendKeys(userPass);
        new Select(driver.findElement(role)).selectByVisibleText(userRole);
        driver.findElement(loginBtn).click();
    }
}