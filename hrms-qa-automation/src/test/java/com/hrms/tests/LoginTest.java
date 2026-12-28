package com.hrms.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrms.config.ConfigReader;
import com.hrms.driver.DriverFactory;
import com.hrms.pages.DashboardPage;
import com.hrms.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "Valid credentials should open the dashboard")
    public void validLoginShouldOpenDashboard() {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.loginAs(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );

        Assert.assertTrue(
                new DashboardPage(DriverFactory.getDriver()).isDisplayed(),
                "Dashboard should be visible after successful login"
        );
    }

    @Test(description = "Invalid credentials should show an error message")
    public void invalidLoginShouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.loginAs("wrongUser", "wrongPassword");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Invalid credentials",
                "Invalid login error message is incorrect"
        );
    }
}