package pom_Classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility_Classes.WaitUtils;


public class Login_page  {
	private WebDriver driver;

    // Locators using PageFactory
    @FindBy(name = "username")
    private WebElement username;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginBtn;

    // Constructor
    public Login_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Atomic Actions
    public void enterUsername(String user) {
        WaitUtils.waitForVisible(driver, username, 10);
        username.sendKeys(user);
    }

    public void enterPassword(String pass) {
        WaitUtils.waitForVisible(driver, password, 10);
        password.sendKeys(pass);
    }

    public void clickLogin() {
        WaitUtils.waitForClickable(driver, loginBtn, 10);
        loginBtn.click();
    }
}
