package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class, retryAnalyzer = RetryAnalyzer.class, groups = {"login"})
    public void loginTest(String username, String password, String expectedResult) {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button.radius")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));

        SoftAssert softAssert = new SoftAssert();

        if (expectedResult.equalsIgnoreCase("successful")) {
            softAssert.assertTrue(message.getText().contains("You logged into a secure area!"), "Success message not found");
        } else {
            softAssert.assertTrue(message.getText().contains("Your username is invalid!") ||
                    message.getText().contains("Your password is invalid!"), "Error message not found");
        }

        softAssert.assertAll();
    }

    @Test(dependsOnGroups = {"login"}, groups = {"dashboard"})
    public void dashboardCheck() {
        System.out.println("Dashboard test runs only after successful login tests.");
    }
}
