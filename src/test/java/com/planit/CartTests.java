package com.planit.tests;

import com.planit.pages.CartPage;
import com.planit.pages.HomePage;
import com.planit.pages.ShopPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test(description = "TC3: Verify shop/cart prices, subtotals and total")
    public void tc3_verifyCartCalculations(){
        HomePage home = new HomePage(driver).goTo();
        ShopPage shop = home.openShop();

        // Read prices from the Shop page
        double stuffedFrogPrice = shop.readPrice("Stuffed Frog");
        double fluffyBunnyPrice = shop.readPrice("Fluffy Bunny");
        double valentineBearPrice = shop.readPrice("Valentine Bear");

        // Buy quantities
        shop.buy("Stuffed Frog", 2);
        shop.buy("Fluffy Bunny", 5);
        shop.buy("Valentine Bear", 3);

        CartPage cart = home.openCart();

        // Verify prices (from cart match shop prices)
        Assert.assertEquals(cart.getPrice("Stuffed Frog"), stuffedFrogPrice, 0.001, "Stuffed Frog price mismatch");
        Assert.assertEquals(cart.getPrice("Fluffy Bunny"), fluffyBunnyPrice, 0.001, "Fluffy Bunny price mismatch");
        Assert.assertEquals(cart.getPrice("Valentine Bear"), valentineBearPrice, 0.001, "Valentine Bear price mismatch");

        // Verify subtotals
        Assert.assertEquals(cart.getSubtotal("Stuffed Frog"), stuffedFrogPrice * 2, 0.001, "Stuffed Frog subtotal mismatch");
        Assert.assertEquals(cart.getSubtotal("Fluffy Bunny"), fluffyBunnyPrice * 5, 0.001, "Fluffy Bunny subtotal mismatch");
        Assert.assertEquals(cart.getSubtotal("Valentine Bear"), valentineBearPrice * 3, 0.001, "Valentine Bear subtotal mismatch");

        // Verify total equals sum of subtotals
        double expectedTotal = (stuffedFrogPrice * 2) + (fluffyBunnyPrice * 5) + (valentineBearPrice * 3);
        Assert.assertEquals(cart.getTotal(), expectedTotal, 0.001, "Cart total mismatch");
    }
}
