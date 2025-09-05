package com.planit.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public double getProductPrice(String productName) {
        WebElement priceEl = driver.findElement(By.xpath("//td[text()='" + productName + "']/following-sibling::td[1]"));
        return Double.parseDouble(priceEl.getText().replace("$", ""));
    }

    public int getProductQuantity(String productName) {
        WebElement qtyEl = driver.findElement(By.xpath("//td[text()='" + productName + "']/following-sibling::td[2]/input"));
        return Integer.parseInt(qtyEl.getAttribute("value"));
    }

    public double getProductSubtotal(String productName) {
        WebElement subEl = driver.findElement(By.xpath("//td[text()='" + productName + "']/following-sibling::td[3]"));
        return Double.parseDouble(subEl.getText().replace("$", ""));
    }

    public double getTotal() {
        WebElement totalEl = driver.findElement(By.id("total"));
        return Double.parseDouble(totalEl.getText().replace("Total: ", "").replace("$", ""));
    }
}
