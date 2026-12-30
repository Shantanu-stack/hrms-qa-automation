package com.hrms.tests;

import com.hrms.config.ConfigReader;
import com.hrms.driver.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.hrms.pages.LoginPage;
public class BaseTest {
	@BeforeMethod
	public void setUp() {
	    DriverFactory.startDriver();

	    new LoginPage(DriverFactory.getDriver())
	            .open(ConfigReader.get("baseUrl"));
	}
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
