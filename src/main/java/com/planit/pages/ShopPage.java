package com.planit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShopPage {
    private WebDriver driver;

    public ShopPage(WebDriver driver) {
        this.driver = driver;
    }

    public void buyProduct(String productName, int quantity) {
        By buyBtn = By.xpath("//h4[text()='" + productName + "']/following-sibling::p/a");
        for (int i = 0; i < quantity; i++) {
            driver.findElement(buyBtn).click();
        }
    }

    public void goToCart() {
        driver.findElement(By.id("nav-cart")).click();
    }
}
