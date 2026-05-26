package pages;

import base.BasePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupPage extends BasePage {

    WebDriver driver;

    public SignupPage(WebDriver driver) {

        super(driver);

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // SIGNUP MENU

    @FindBy(id = "signin2")
    WebElement signupMenu;

    // USERNAME

    @FindBy(id = "sign-username")
    WebElement signupUsername;

    // PASSWORD

    @FindBy(id = "sign-password")
    WebElement signupPassword;

    // SIGNUP BUTTON

    @FindBy(xpath = "//button[text()='Sign up']")
    WebElement signupButton;

    // METHODS

    public void clickSignupMenu() {

        click(signupMenu);
    }

    public void enterSignupUsername(String username) {

        type(signupUsername, username);
    }

    public void enterSignupPassword(String password) {

        type(signupPassword, password);
    }

    public void clickSignupButton() {

        click(signupButton);
    }

}