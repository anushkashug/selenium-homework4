package com.anashughliashvili.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

class AlertTests extends BaseTest {

    @Test
    public void handleTextboxAlert() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
        driver.findElement(By.xpath("//button[contains(text(),'prompt box')]")).click();

        Alert alert = driver.switchTo().alert();
        String inputText = "Ana Shughliashvili";
        alert.sendKeys(inputText);
        alert.accept();

        String result = driver.findElement(By.id("demo1")).getText();
        Assert.assertTrue(result.contains(inputText), "Alert text not found in result!");
    }
}
