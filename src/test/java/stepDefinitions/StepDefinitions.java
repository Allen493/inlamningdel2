package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StepDefinitions {

    WebDriver driver;

    @Given("I am on the registration page")
    public void iAmOnTheRegistrationPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("file:///C:/Users/Allen/Downloads/Register/Register.html");
    }

    @When("I fill in all required member details fields correctly")
    public void fillFormCorrectly() {
        driver.findElement(By.id("dp")).sendKeys("01/01/1990");
        driver.findElement(By.id("member_firstname")).sendKeys("Test");
        driver.findElement(By.id("member_lastname")).sendKeys("User");
        driver.findElement(By.id("member_emailaddress")).sendKeys("Testuser@example.com");
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys("Testuser@example.com");
        driver.findElement(By.id("signupunlicenced_password")).sendKeys("mittlosen123!");
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys("mittlosen123!");
    }

    @When("I fill in all required member details fields correctly except last name")
    public void fillFormWithoutLastName() {
        driver.findElement(By.id("dp")).sendKeys("01/01/1990");
        driver.findElement(By.id("member_firstname")).sendKeys("Test");
        driver.findElement(By.id("member_emailaddress")).sendKeys("Testuser@example.com");
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys("Testuser@example.com");
        driver.findElement(By.id("signupunlicenced_password")).sendKeys("mittlosen123!");
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys("mittlosen123!");
    }

    @When("I fill in all required member details fields with mismatched passwords")
    public void fillFormWithWrongPasswords() {
        driver.findElement(By.id("dp")).sendKeys("01/01/1990");
        driver.findElement(By.id("member_firstname")).sendKeys("Test");
        driver.findElement(By.id("member_lastname")).sendKeys("User");
        driver.findElement(By.id("member_emailaddress")).sendKeys("Testuser@example.com");
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys("Testuser@example.com");
        driver.findElement(By.id("signupunlicenced_password")).sendKeys("mittlosen123!");
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys("mittlosen13!");
    }

    //@And("I accept the terms and conditions")
//public void acceptTerms() {
//    driver.findElement(By.id("sign_up_25")).click();
    @And("I accept the terms and conditions")
    public void acceptTerms() {
        WebElement checkbox = driver.findElement(By.id("sign_up_25"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    @And("I do not accept the terms and conditions")
    public void doNotAcceptTerms() {
    }

    //@And("I confirm I am aged over 18")
    //public void confirmAge() {
    //    driver.findElement(By.id("sign_up_26")).click();

    // “Jag använder JavascriptExecutor för att klicka på checkboxarna eftersom vanliga .click()
    // ibland inte fungerar när elementet är dolt eller inte helt renderat i webbläsaren.”

    @And("I confirm I am aged over 18")
    public void confirmAge() {
        WebElement ageCheckbox = driver.findElement(By.id("sign_up_26"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ageCheckbox);
    }

   // @And("I agree on the code of ethics")
    //public void agreeEthics() {
       // driver.findElement(By.id("fanmembersignup_agreetocodeofethicsandconduct")).click();
        @And("I agree on the code of ethics")
        public void agreeEthics() {
            WebElement ethicsCheckbox = driver.findElement(By.id("fanmembersignup_agreetocodeofethicsandconduct"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ethicsCheckbox);
    }

    @And("I click {string}")
    public void clickButton(String value) {
        driver.findElement(By.cssSelector("input[value='" + value + "']")).click();
    }

    @Then("I should see the message {string}")
    public void verifyMessage(String expectedText) {
        WebElement message = driver.findElement(By.xpath("//*[text()='" + expectedText + "']"));
        assertEquals(expectedText, message.getText());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

//Varningar om CDP kan ignoreras, de påverkar inte testresultatet
