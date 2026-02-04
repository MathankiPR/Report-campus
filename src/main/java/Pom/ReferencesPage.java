package Pom;

import Utils.TestFailedException;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ReferencesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By referencesLink = By.xpath("//a[normalize-space()='References']");
    private By referencesHeader = By.xpath("//h1[contains(normalize-space(),'References')]");
    private By feeCategoryLink = By.xpath("//h2[contains(text(),' fee Category ')]/../../..");

    public ReferencesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickReferences() throws TestFailedException {
        try {
            WebElement ref = wait.until(ExpectedConditions.elementToBeClickable(referencesLink));
            scrollIntoView(ref);
            ref.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            throw new TestFailedException("Failed to click References.", e);
        }
    }

    public boolean verifyReferencesHeader() throws TestFailedException {
        try {
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(referencesHeader));
            return header.isDisplayed();
        } catch (Exception e) {
            throw new TestFailedException("References header not visible.", e);
        }
    }

    public void clickFeeCategory() throws TestFailedException {
        try {
            WebElement feeCategory = wait.until(ExpectedConditions.elementToBeClickable(feeCategoryLink));
            scrollIntoView(feeCategory);
            feeCategory.click();
        } catch (Exception e) {
            throw new TestFailedException("Failed to click Fee Category.", e);
        }
    }

    private void scrollIntoView(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'auto', block:'center'})", el);
    }
}
