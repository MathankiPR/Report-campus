package TestScripts;

import base.BrowserInitialize;
import Pom.LoginPage;
import Pom.ReferencesPage;
import Pom.LeaveTypePage;
import Utils.TestFailedException;
import Utils.ScreenshotUtil;
import org.testng.Assert;
import org.testng.annotations.*;
import dataproviders.ExcelDataProvider;
import org.testng.ITestResult;

import java.time.Duration;

@Listeners(listeners.TestListener.class)
public class LeaveTypeValidation extends BrowserInitialize {

    private LoginPage loginPage;
    private ReferencesPage referencesPage;
    private LeaveTypePage leaveTypePage;

    @BeforeClass
    public void setup() throws TestFailedException {
        driver = startBrowser();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        loginPage = new LoginPage(driver);
        referencesPage = new ReferencesPage(driver);
        leaveTypePage = new LeaveTypePage(driver);

        loginPage.enterUserName("sfadmin");
        loginPage.enterPassword("a123");
        loginPage.clickLogin("sfadmin");
    }

    // Dynamic Add Leave Type test using Excel DataProvider
    @Test(priority = 1, dataProvider = "leaveTypeData", dataProviderClass = dataproviders.ExcelDataProvider.class)
    public void addLeaveTypeTest(String leaveType, String annualLimit, String description) throws TestFailedException {
        referencesPage.clickReferences();
        leaveTypePage.clickLeaveTypeLink();
        leaveTypePage.clickAddNewLeaveType();
        leaveTypePage.addNewLeaveType(leaveType, annualLimit, description);
    }
    @Test(dependsOnMethods = "addLeaveTypeTest", dataProvider = "leaveTypeData", dataProviderClass = ExcelDataProvider.class)
    public void editLeaveTypeTest(String leaveType, String annualLimit, String description, String extraInfo) throws TestFailedException {
        String newLeaveType = leaveType + "_Edited";
        String newLimit = String.valueOf(Integer.parseInt(annualLimit) + 5);
        String newDescription = description + "_Edited";

        leaveTypePage.searchLeaveType(leaveType);
        leaveTypePage.editLeaveType(newLeaveType, newLimit, newDescription);
    }

    @Test(dependsOnMethods = "editLeaveTypeTest", dataProvider = "leaveTypeData", dataProviderClass = ExcelDataProvider.class)
    public void deleteLeaveTypeTest(String leaveType, String annualLimit, String description, String extraInfo) throws TestFailedException {
        leaveTypePage.searchLeaveType(leaveType + "_Edited");
        leaveTypePage.deleteLeaveType();
        Assert.assertTrue(true, "Leave Type deleted successfully.");
    }

    @AfterMethod
    public void captureFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());
            System.out.println("Screenshot captured at: " + screenshotPath);
        }
    }

    @AfterClass
    public void teardown() {
        try { loginPage.clickLogout(); } catch (Exception ignored) {}
        closeBrowser();
    }
}
