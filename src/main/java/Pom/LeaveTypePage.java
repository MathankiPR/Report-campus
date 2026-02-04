package Pom;

import Utils.TestFailedException;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LeaveTypePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // XPaths
    private By leaveTypeLink = By.xpath("//h2[contains(text(),' leave types ')]/../../..");
    private By addNewLeaveTypeBtn = By.xpath("//button[@class='btn btn-primary btn-sm col-span-3 col-start-10 font-medium capitalize']");
    private By leaveTypeInput = By.xpath("//input[@placeholder='Add Grievance type (eg: Academic)']");
    private By descriptionInput = By.xpath("//input[@class='p-inputtext p-component ng-untouched ng-pristine ng-invalid']");
    private By annualLeaveLimitInput = By.xpath("//input[@formcontrolname='annualleavelimit']");
    private By saveButton = By.xpath("//button[.=' Save ']");
    private By searchInput = By.xpath("//input[@id='filter-text-box']");
    private By editButton = By.xpath("(//button[@title='Edit'])[1]");
    private By updateButton = By.xpath("//button[@type='submit']");
    private By deleteButton = By.xpath("(//button[@title='Delete'])[1]");
    private By deleteConfirmBtn = By.xpath("(//span[contains(text(),'Delete')])[2]");

    public LeaveTypePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickLeaveTypeLink() throws TestFailedException {
        try {
            Thread.sleep(2000);
            WebElement leaveType = wait.until(ExpectedConditions.elementToBeClickable(leaveTypeLink));
            scrollIntoView(leaveType);
            leaveType.click();
        } catch (Exception e) {
            throw new TestFailedException("Failed to click Leave Type link.", e);
        }
    }

    public void clickAddNewLeaveType() throws TestFailedException {
        try {
            WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addNewLeaveTypeBtn));
            scrollIntoView(addBtn);
            addBtn.click();
        } catch (Exception e) {
            throw new TestFailedException("Failed to click Add New Leave Type button.", e);
        }
    }

    public void addNewLeaveType(String leaveType, String annualLimit, String description) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(leaveTypeInput)).sendKeys(leaveType);
        wait.until(ExpectedConditions.visibilityOfElementLocated(annualLeaveLimitInput)).sendKeys(annualLimit);
        if (description != null && !description.isEmpty()) {
            driver.findElement(descriptionInput).sendKeys(description);
        }
        driver.findElement(saveButton).click();

        // Error popup handling with back button
        try {
            WebElement errorPopup = wait.withTimeout(Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Error')]")));
            if (errorPopup.isDisplayed()) {
                driver.findElement(By.xpath("//img[@class='cursor-pointer']")).click();
            }
        } catch (Exception ignored) {
        }
    }

    public void searchLeaveType(String leaveType) throws TestFailedException {
        try {
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
            searchBox.clear();
            searchBox.sendKeys(leaveType);
        } catch (Exception e) {
            throw new TestFailedException("Failed to search Leave Type.", e);
        }
    }

    public void editLeaveType(String newLeaveType, String newLimit, String newDescription) throws TestFailedException {
        try {
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();

            WebElement leaveTypeField = wait.until(ExpectedConditions.visibilityOfElementLocated(leaveTypeInput));
            leaveTypeField.clear();
            leaveTypeField.sendKeys(newLeaveType);

            WebElement limitField = wait.until(ExpectedConditions.visibilityOfElementLocated(annualLeaveLimitInput));
            limitField.clear();
            limitField.sendKeys(newLimit);

            WebElement descField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@formcontrolname='leavetypedescription']")));
            descField.clear();
            descField.sendKeys(newDescription);

            wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
        } catch (Exception e) {
            throw new TestFailedException("Failed to edit Leave Type.", e);
        }
    }

    public void deleteLeaveType() throws TestFailedException {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
            wait.until(ExpectedConditions.elementToBeClickable(deleteConfirmBtn)).click();
        } catch (Exception e) {
            throw new TestFailedException("Failed to delete Leave Type.", e);
        }
    }

    private void scrollIntoView(WebElement el) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'auto', block:'center'})", el);
    }
}
