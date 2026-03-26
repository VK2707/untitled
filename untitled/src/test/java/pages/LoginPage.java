package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "login_username")
    public WebElement userName;

    @FindBy(id = "login_username")
    public WebElement password;

    @FindBy(id = "login_username")
    public WebElement login;


}
