package com.test;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;



public class sauce {

WebDriver driver;
WebDriverWait wait;

@BeforeTest 
private void user_open_browser() {
    WebDriverManager.chromedriver().setup();

    ChromeOptions options = new ChromeOptions();

    
    Map<String, Object> prefs = new HashMap<>();
    prefs.put("credentials_enable_service", false);
    prefs.put("profile.password_manager_enabled", false);
    prefs.put("profile.password_manager_leak_detection", false);

    options.setExperimentalOption("prefs", prefs);

    driver = new ChromeDriver(options);
    wait = new WebDriverWait(driver, 5);

    driver.manage().window().maximize();
    driver.get("https://www.saucedemo.com");
}



@Test (priority = 0)
private void link_validation() {
    wait.until(ExpectedConditions.urlContains("saucedemo"));
}
@Test (priority = 1)
private void enter_cred(){
    driver.findElement(By.id("user-name")).sendKeys("standard_user");
    driver.findElement(By.id("password")).sendKeys("secret_sauce");
    driver.findElement(By.id("login-button")).click();
    Assert.assertEquals(driver.getCurrentUrl(), ("https://www.saucedemo.com/inventory.html"));
}

@Test (priority = 2)
private void wait_validate(){
    wait.until(ExpectedConditions.urlContains("/inventory.html"));
    Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[1]/div[2]")).isDisplayed());
    Assert.assertTrue(driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).isDisplayed());
}

@Test (priority = 3)
private void add_to_chart() throws InterruptedException {
    driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    Thread.sleep(3000);
    Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).isDisplayed());
}

@Test (priority = 4)
private void open_chart() throws InterruptedException{
    driver.get("https://www.saucedemo.com/cart.html");
    Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
    Assert.assertTrue(driver.findElement(By.id("checkout")).isDisplayed());
    Thread.sleep(2000);
    
    
}
@Test (priority = 5)
private void checkout()throws InterruptedException{
    driver.findElement(By.id("checkout")).click();

}

@Test (priority = 6)
private void checkout_s1() throws InterruptedException{
    Thread.sleep(2000);
    driver.findElement(By.id("first-name")).sendKeys("faqih");
    driver.findElement(By.id("last-name")).sendKeys("qqq");
    driver.findElement(By.id("postal-code")).sendKeys("12345");
    driver.findElement(By.id("continue")).click();
    Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");

}

@Test (priority = 7)
private void finish_co(){
    driver.findElement(By.id("finish")).click();
    Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-complete.html");
    Assert.assertTrue(driver.findElement(By.id("back-to-products")).isDisplayed());

}

@Test (priority = 8)
private void home(){
    driver.findElement(By.id("back-to-products")).click();
    Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
}

@AfterTest 
private void finish() {
    driver.quit();
}
    
}
