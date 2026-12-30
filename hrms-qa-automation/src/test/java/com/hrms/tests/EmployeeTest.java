package com.hrms.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrms.config.ConfigReader;
import com.hrms.driver.DriverFactory;
import com.hrms.pages.DashboardPage;
import com.hrms.pages.EmployeePage;
import com.hrms.pages.LoginPage;

public class EmployeeTest extends BaseTest {

    @Test(description = "Admin should be able to add a new employee")
    public void adminShouldAddNewEmployee() {

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.loginAs(
                ConfigReader.get("username"),
                ConfigReader.get("password")
        );

        Assert.assertTrue(
                new DashboardPage(DriverFactory.getDriver()).isDisplayed(),
                "Dashboard was not displayed after login"
        );

        EmployeePage employeePage =
                new EmployeePage(DriverFactory.getDriver());

        employeePage.openAddEmployeePage();

        employeePage.addEmployee(
                "Test",
                "Employee" + System.currentTimeMillis()
        );

        Assert.assertTrue(
                employeePage.isEmployeeSavedSuccessfully(),
                "Employee was not saved successfully"
        );
    }
}