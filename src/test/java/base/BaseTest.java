package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.get("http://127.0.0.1:5500/index.html");
        driver.get("file:///C:/Users/Shubham/eclipse-workspace/HealthcareAutomation/healthcare-app/index.html");
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
    }

    @AfterMethod
    public void tearDown() {
    	if (driver != null) {
        driver.quit();
    }
    }
}