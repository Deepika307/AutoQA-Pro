package com.srm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    By cartMenu = By.xpath("//a[@href='/view_cart']");
    By proceedToCheckoutBtn = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    By loginLink = By.xpath("//u[text()='Register / Login']");
    By cartItem = By.className("cart_info");
    By removeProduct2 = By.xpath("//a[@data-product-id='2']");
    By cartTable = By.id("cart_info_table");

    // Open cart
    public void openCart() {
        click(cartMenu);
    }
    public void removeSecondProduct() {
        driver.findElement(removeProduct2).click();
    }
    // Proceed to checkout
    public void clickProceedToCheckout() {
        click(proceedToCheckoutBtn);
    }

    // Click Register/Login
    public void clickRegisterLogin() {
        click(loginLink);
    }
    
   
   
    public int getCartItemCount() {
        return driver.findElements(cartItem).size();
    }

    // Verify cart has items
    public boolean isProductInCart() {
        try {
            waitForElement(cartItem);
            return driver.findElement(cartItem).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
   
}