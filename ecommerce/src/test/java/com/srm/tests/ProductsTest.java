package com.srm.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.srm.base.BaseTest;
import com.srm.pages.CartPage;
import com.srm.pages.ProductsPage;

public class ProductsTest extends BaseTest {

    
    @Test
    public void productsPageTest() {

        ProductsPage products = new ProductsPage(driver);
        CartPage cart = new CartPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("Opening Products Page");

        // Step 1
        products.clickProducts();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-image-wrapper")));

        // Step 2
        int count = products.getProductsCount();
        System.out.println("Total Products: " + count);

        // Step 3
        products.searchProduct("Tshirt");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-image-wrapper")));

        // Step 4
        products.addTwoProductsToCart();

        // Step 5
        products.clickViewCart();

        // ✅ IMPORTANT: Wait for CART page (not product page)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_info_table")));

        // Step 6 → Remove only product id=2
        cart.removeSecondProduct();

        // Step 7 → Wait after removal
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_info_table")));

        // Step 8 → Checkout
        cart.clickProceedToCheckout();

        System.out.println("Flow completed successfully ");
    }
}