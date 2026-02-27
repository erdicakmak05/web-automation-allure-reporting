package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.interactions.Actions;
import pages.HomePage;
import utilities.ConfigReader;
import utilities.Driver;
import utilities.ReusableMethods;

public class US1001_positiveLoginTestStepDefinitions {
    HomePage homePage = new HomePage();

    @Given("user navigates to {string} page")
    public void userNavigatesToPage(String url) {
        Driver.getDriver().get(ConfigReader.getProperty("URL"));
    }
    @Given("user clicks the login link")
    public void userClicksTheLoginLink() {
        Actions actions = new Actions(Driver.getDriver());
        actions.moveToElement(homePage.girisYapHoverElement).perform();
        homePage.girisYapButtonHomePage.click();
    }
    @Then("user enters {string} as email")
    public void userEntersAsEmail(String mail) {
        homePage.emailTextBox.sendKeys(ConfigReader.getProperty(mail));
    }
    @Then("user enters {string} as password")
    public void userEntersAsPassword(String password) {
        homePage.passwordTextBox.sendKeys(ConfigReader.getProperty(password));
    }
    @Then("user clicks the login button")
    public void userClicksTheLoginButton() {
        homePage.girisYapLoginButton.click();
    }
    @Then("user verifies successful login")
    public void userVerifiesSuccessfulLogin() {
        Assert.assertTrue(homePage.hesabimElement.isDisplayed());
    }
    @Then("user closes the page")
    public void userClosesThePage() {
        Driver.closeDriver();
    }

    @Then("user enters {string} as username")
    public void userEntersAsUsername(String arg0) {
        homePage.emailTextBox.sendKeys(ConfigReader.getProperty("ValidUsername"));
    }
}
