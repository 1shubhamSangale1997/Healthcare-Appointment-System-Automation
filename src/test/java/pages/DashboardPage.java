
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DashboardPage {

    WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By doctorDropdown = By.id("doctorSelect");
    By dateField = By.id("appointmentDate");
    By bookButton = By.xpath("//button[contains(text(),'Book')]");
    By logoutButton = By.xpath("//button[contains(text(),'Logout')]");

    // Book Appointment Method
    public void bookAppointment(String date) {

        if (!date.isEmpty()) {
            driver.findElement(dateField).sendKeys(date);
        }

        driver.findElement(bookButton).click();
    }

    // Logout Method
    public void logout() {
        driver.findElement(logoutButton).click();
    }
}