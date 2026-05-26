package pages;

import base.BasePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        super(driver);

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // LOGIN MENU

    @FindBy(id = "login2")
    WebElement loginMenu;

    // USERNAME

    @FindBy(id = "loginusername")
    WebElement usernameTextbox;

    // PASSWORD

    @FindBy(id = "loginpassword")
    WebElement passwordTextbox;

    // LOGIN BUTTON

    @FindBy(xpath = "//button[text()='Log in']")
    WebElement loginButton;

    // WELCOME USER

    @FindBy(id = "nameofuser")
    WebElement welcomeUser;

    // METHODS

    public void clickLoginMenu() {

        click(loginMenu);
    }

    public void enterUsername(String username) {

        type(usernameTextbox, username);
    }

    public void enterPassword(String password) {

        type(passwordTextbox, password);
    }

    public void clickLoginButton() {

        click(loginButton);
    }

    public String getWelcomeText() {

        return getText(welcomeUser);
    }

}