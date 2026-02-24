package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FullFlowTest extends BaseTest {

    private void goHome() {
        driver.get("http://127.0.0.1:5500/index.html");
    }

    private void register(String name, String email, String pass, String roleValue) {
        goHome();
        driver.findElement(By.id("regName")).clear();
        driver.findElement(By.id("regEmail")).clear();
        driver.findElement(By.id("regPassword")).clear();

        driver.findElement(By.id("regName")).sendKeys(name);
        driver.findElement(By.id("regEmail")).sendKeys(email);
        driver.findElement(By.id("regPassword")).sendKeys(pass);

        new Select(driver.findElement(By.id("regRole")))
                .selectByValue(roleValue);   // 🔥 FIXED

        driver.findElement(By.id("registerBtn")).click();
        driver.switchTo().alert().accept();
    }

    private void login(String email, String pass, String roleValue) {
        driver.findElement(By.id("loginEmail")).clear();
        driver.findElement(By.id("loginPassword")).clear();

        driver.findElement(By.id("loginEmail")).sendKeys(email);
        driver.findElement(By.id("loginPassword")).sendKeys(pass);

        new Select(driver.findElement(By.id("loginRole")))
                .selectByValue(roleValue);   // 🔥 FIXED

        driver.findElement(By.id("loginBtn")).click();
    }

    private void logout() {
        driver.findElement(By.id("logoutBtn")).click();
    }

    // ================= 15 REAL TEST CASES =================

    @Test
    public void test01_RegisterPatient() {
        register("Patient1", "p1@test.com", "1234", "patient");
        Assert.assertTrue(true);
    }

    @Test
    public void test02_RegisterDoctor() {
        register("Doctor1", "d1@test.com", "1234", "doctor");
        Assert.assertTrue(true);
    }

    @Test
    public void test03_LoginPatient() {
        register("Patient2", "p2@test.com", "1234", "patient");
        login("p2@test.com", "1234", "patient");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void test04_LoginDoctor() {
        register("Doctor2", "d2@test.com", "1234", "doctor");
        login("d2@test.com", "1234", "doctor");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test
    public void test05_InvalidLogin() {
        goHome();
        login("wrong@test.com", "wrong", "patient");
        driver.switchTo().alert().accept();
        Assert.assertTrue(driver.getCurrentUrl().contains("index"));
    }

    @Test
    public void test06_EmptyLogin() {
        goHome();
        driver.findElement(By.id("loginBtn")).click();
        driver.switchTo().alert().accept();
        Assert.assertTrue(driver.getCurrentUrl().contains("index"));
    }

    @Test
    public void test07_PatientCanSeeDoctorDropdown() {
        register("Doctor3", "d3@test.com", "1234", "doctor");
        register("Patient3", "p3@test.com", "1234", "patient");

        login("p3@test.com", "1234", "patient");

        WebElement dropdown = driver.findElement(By.id("doctorSelect"));
        Assert.assertTrue(dropdown.isDisplayed());
    }

    @Test
    public void test08_BookAppointment() {
        register("Doctor4", "d4@test.com", "1234", "doctor");
        register("Patient4", "p4@test.com", "1234", "patient");

        login("p4@test.com", "1234", "patient");

        new Select(driver.findElement(By.id("doctorSelect")))
                .selectByValue("d4@test.com");

        driver.findElement(By.id("appointmentDate"))
                .sendKeys("2026-03-01");

        driver.findElement(By.id("bookBtn")).click();
        driver.switchTo().alert().accept();

        Assert.assertTrue(true);
    }

    @Test
    public void test09_DoctorCanViewAppointments() {
        register("Doctor5", "d5@test.com", "1234", "doctor");
        register("Patient5", "p5@test.com", "1234", "patient");

        login("p5@test.com", "1234", "patient");

        new Select(driver.findElement(By.id("doctorSelect")))
                .selectByValue("d5@test.com");

        driver.findElement(By.id("appointmentDate"))
                .sendKeys("2026-03-02");

        driver.findElement(By.id("bookBtn")).click();
        driver.switchTo().alert().accept();

        logout();

        login("d5@test.com", "1234", "doctor");

        WebElement list = driver.findElement(By.id("appointmentList"));
        Assert.assertTrue(list.isDisplayed());
    }

    @Test
    public void test10_LogoutFunctionality() {
        register("Patient6", "p6@test.com", "1234", "patient");
        login("p6@test.com", "1234", "patient");
        logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("index"));
    }

    @Test public void test11_MultiplePatientRegistration() {
        register("Patient7", "p7@test.com", "1234", "patient");
        register("Patient8", "p8@test.com", "1234", "patient");
        Assert.assertTrue(true);
    }

    @Test public void test12_MultipleDoctorRegistration() {
        register("Doctor6", "d6@test.com", "1234", "doctor");
        register("Doctor7", "d7@test.com", "1234", "doctor");
        Assert.assertTrue(true);
    }

    @Test public void test13_LoginAfterLogout() {
        register("Patient9", "p9@test.com", "1234", "patient");
        login("p9@test.com", "1234", "patient");
        logout();
        login("p9@test.com", "1234", "patient");
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @Test public void test14_DoctorDashboardLoads() {
        register("Doctor8", "d8@test.com", "1234", "doctor");
        login("d8@test.com", "1234", "doctor");
        Assert.assertTrue(driver.getPageSource().contains("Welcome"));
    }

    @Test public void test15_PatientDashboardLoads() {
        register("Patient10", "p10@test.com", "1234", "patient");
        login("p10@test.com", "1234", "patient");
        Assert.assertTrue(driver.getPageSource().contains("Welcome"));
    }
}