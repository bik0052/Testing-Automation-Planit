package com.planit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {
    private WebDriver driver;

    private By submitBtn = By.cssSelector("a.btn-contact");
    private By forename = By.id("forename");
    private By email = By.id("email");
    private By message = By.id("message");
    private By successMsg = By.className("alert-success");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    public void setForename(String name) {
        driver.findElement(forename).sendKeys(name);
    }

    public void setEmail(String emailVal) {
        driver.findElement(email).sendKeys(emailVal);
    }

    public void setMessage(String msg) {
        driver.findElement(message).sendKeys(msg);
    }

    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText();
    }
}
