package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By name = By.id("regName");
    private By email = By.id("regEmail");
    private By password = By.id("regPassword");
    private By role = By.id("regRole");
    private By registerBtn = By.id("registerBtn");

    public void registerUser(String userName, String userEmail, String userPass, String userRole) {
        driver.findElement(name).sendKeys(userName);
        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).sendKeys(userPass);
        new Select(driver.findElement(role)).selectByVisibleText(userRole);
        driver.findElement(registerBtn).click();
        driver.switchTo().alert().accept();
    }
}