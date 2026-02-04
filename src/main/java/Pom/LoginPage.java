package Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import Utils.TestFailedException;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By loginHeader = By.xpath("//h2[contains(text(),'Login')]");
    private By usernameInput = By.xpath("//input[@placeholder='Username']");
    private By passwordInput = By.xpath("//input[@placeholder='Password']");
    private By loginBtn = By.xpath("//button[normalize-space()='Log In']");
    private By loggedInUser = By.xpath("//p[contains(text(),'WELCOME ')]");
    private By logoutBtn = By.xpath("//a[contains(text(),'Logout')]/..");
    private By userIcon= By.xpath("//div[contains(text(),'Springdale High')]");
    private By errorMessage = By.xpath("//p[contains(text(),'Invalid credentials')]"); // optional, if app shows this

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isLoginHeaderVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginHeader)).isDisplayed();
    }

    public void enterUserName(String user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).clear();
        driver.findElement(usernameInput).sendKeys(user);
    }

    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).clear();
        driver.findElement(passwordInput).sendKeys(pwd);
    }

    public void clickLogin(String userName) throws TestFailedException {
        try {
            WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
            login.click();

            // Short wait to check if error message appears
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            try {
                WebElement error = shortWait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
                throw new TestFailedException("❌ Login failed for user: " + userName + " (Invalid credentials)");
            } catch (Exception ignored) {
                // error message not visible, continue
            }

            // Wait for WELCOME text to confirm login
            wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUser));

        } catch (Exception e) {
            throw new TestFailedException("❌ Login Failed-Invalid credentials for user: " + userName, e);
        }
    }

    public String getLoggedInText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUser)).getText();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(userIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
    }
}