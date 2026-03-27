package tests;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExtentManager;

public class LoginTest extends BaseTest
{
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void startReport()
    {
        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setUpTest()
    {
        setUp();
    }


    @Test
    public void validLoginTest()
    {
        test = extent.createTest("Valid Login Test");

        LoginPage login = new LoginPage(driver);
        login.login("Admin","admin123");

        DashboardPage dashboard = new DashboardPage(driver);

        test.info("Logged In Via Valid Credentials");

        Assert.assertTrue(dashboard.isDashboardVisible());
        test.pass("Dashboard is visible - Test Passes");

    }
    @Test
    public void invalidLoginTest()
    {
        test = extent.createTest("Invalid Login Test");

        LoginPage login = new LoginPage(driver);
        login.login("wrong","1234");

        String errMsg = login.getErrorMessage();

        test.info("Attempted Via Valid Wrong Credentials");

        Assert.assertTrue(errMsg.contains("Invalid"));
        test.pass("Error Message validated - Test Passes");

    }




    @AfterMethod
    public void closeTest()
    {
        tearDown();
    }

    @AfterSuite
    public void endReport()
    {
        extent.flush();
    }
}
