package com.planit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToContactPage() {
        driver.findElement(By.linkText("Contact")).click();
    }

    public void goToShopPage() {
        driver.findElement(By.linkText("Shop")).click();
    }
}
