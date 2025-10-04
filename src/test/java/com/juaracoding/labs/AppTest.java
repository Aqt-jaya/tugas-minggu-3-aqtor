package com.juaracoding.labs;

import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.juaracoding.labs.screens.InventoryScreen;
import com.juaracoding.labs.screens.LoginScreen;
import com.juaracoding.labs.services.DriverService;

import io.appium.java_client.android.AndroidDriver;

public class AppTest {

    @Test
    public void addToCartTest() throws MalformedURLException {
        AndroidDriver driver = DriverService.buildDriver();

        LoginScreen loginScreen = new LoginScreen(driver);
        loginScreen.login();

        // Inisialisasi InventoryScreen dan indeks produk yang akan diuji
        InventoryScreen inventoryScreen = new InventoryScreen(driver);
        int productIndex = 0;

        // Test 1: Verifikasi Product Name
        String expectedProductName = "Sauce Labs Backpack";
        String actualProductName = inventoryScreen.getProductNameBy(productIndex);
        System.out.println("Expected Product Name: " + expectedProductName);
        System.out.println("Actual Product Name: " + actualProductName);
        Assert.assertEquals(actualProductName, expectedProductName);

        // Aksi: Klik tombol Add to Cart
        inventoryScreen.addToCartBy(productIndex);

        // Test 2: Verifikasi Button berubah jadi REMOVE
        String expectedButtonText = "REMOVE";
        String actualButtonText = inventoryScreen.getButtonRemoveCartBy(productIndex);
        System.out.println("Expected Button Text: " + expectedButtonText);
        System.out.println("Actual Button Text: " + actualButtonText);
        Assert.assertEquals(actualButtonText, expectedButtonText);

        // Test 3: Verifikasi Ikon keranjang menunjukan angka 1
        String expectedCartTotal = "1";
        String actualCartTotal = inventoryScreen.getTotalCart();
        System.out.println("Expected Cart Total: " + expectedCartTotal);
        System.out.println("Actual Cart Total: " + actualCartTotal);
        Assert.assertEquals(actualCartTotal, expectedCartTotal);

        driver.quit();
    }
}
