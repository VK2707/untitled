package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import pages.LoginPage;

import static org.testng.Assert.assertTrue;

public class LoginSteps {

    WebDriver driver = Hooks.getDriver();
    LoginPage loginPage;



    @Given("I open the login page")
    public void iOpenTheLoginPage() {
        driver.get("https://ey.corpmerchandise.com/user/login");
    }

    @When("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String username, String password) {
        driver.findElement(By.id("login_username")).sendKeys(username);
        driver.findElement(By.id("login_password")).sendKeys(password);
    }

    @And("I click the login button")
    public void iClickTheLoginButton() {
        driver.findElement(By.xpath("//*[@data-test-selector=\"btnLogin\"]")).click();
    }

    @Then("I should see the home page")
    public void iShouldSeeTheHomePage() {
        System.out.println(driver.getTitle());
        boolean isHomeVisible = driver.getTitle().contains("EY Corporate Merchandise Store");
        assertTrue(isHomeVisible, "EY Corporate Merchandise Store page is not displayed!");

    }



}
