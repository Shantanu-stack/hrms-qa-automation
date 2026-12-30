package com.hrms.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmployeePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pimMenu =
            By.xpath("//span[normalize-space()='PIM']");

    private final By addEmployeeMenu =
            By.xpath("//a[normalize-space()='Add Employee']");

    private final By firstName =
            By.name("firstName");

    private final By lastName =
            By.name("lastName");

    private final By saveButton =
            By.cssSelector("button[type='submit']");

    private final By formLoader =
            By.cssSelector(".oxd-form-loader");

    private final By personalDetailsHeader =
            By.xpath("//h6[normalize-space()='Personal Details']");

    public EmployeePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public EmployeePage openAddEmployeePage() {

        wait.until(ExpectedConditions.elementToBeClickable(pimMenu))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeMenu))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));

        return this;
    }

    public void addEmployee(String first, String last) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(first);

        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName))
                .sendKeys(last);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));

        WebElement save =
                wait.until(ExpectedConditions.elementToBeClickable(saveButton));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                save
        );

        wait.until(ExpectedConditions.invisibilityOfElementLocated(formLoader));

        save.click();
    }

    public boolean isEmployeeSavedSuccessfully() {

        return wait.until(driver ->
                driver.getCurrentUrl().contains("pim/viewPersonalDetails")
                || !driver.findElements(personalDetailsHeader).isEmpty()
        );
    }
}