package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SignupPage;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void verifySignupAndLogin() {

        SignupPage signupPage = new SignupPage(driver);

        String username = "durai" + System.currentTimeMillis();
        String password = "12345";

        signupPage.clickSignupMenu();
        signupPage.enterSignupUsername(username);
        signupPage.enterSignupPassword(password);
        signupPage.clickSignupButton();

        // WAIT FOR ALERT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String signupAlert = alert.getText();

        System.out.println(signupAlert);

        alert.accept();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLoginMenu();
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        String actualText = loginPage.getWelcomeText();

        Assert.assertTrue(actualText.contains(username));
    }
}