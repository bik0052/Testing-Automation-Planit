package com.planit.tests;

import com.planit.pages.CartPage;
import com.planit.pages.HomePage;
import com.planit.pages.ShopPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShopCartTests extends BaseTest {

    @Test
    public void testCase3_cartValidation() {
        HomePage home = new HomePage(driver);
        home.goToShopPage();
        ShopPage shop = new ShopPage(driver);
        shop.buyProduct("Stuffed Frog", 2);
        shop.buyProduct("Fluffy Bunny", 5);
        shop.buyProduct("Valentine Bear", 3);
        shop.goToCart();

        CartPage cart = new CartPage(driver);

        double stuffedPrice = cart.getProductPrice("Stuffed Frog");
        double bunnyPrice = cart.getProductPrice("Fluffy Bunny");
        double bearPrice = cart.getProductPrice("Valentine Bear");

        Assert.assertEquals(cart.getProductSubtotal("Stuffed Frog"), stuffedPrice * 2);
        Assert.assertEquals(cart.getProductSubtotal("Fluffy Bunny"), bunnyPrice * 5);
        Assert.assertEquals(cart.getProductSubtotal("Valentine Bear"), bearPrice * 3);

        double expectedTotal = stuffedPrice * 2 + bunnyPrice * 5 + bearPrice * 3;
        Assert.assertEquals(cart.getTotal(), expectedTotal);
    }
}
