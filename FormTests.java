
    package com.anashughliashvili.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class FormTests extends BaseTest {

        @Test
        public void fillFormAndVerifyPopup() {
            driver.get("https://demoqa.com/automation-practice-form");

            driver.findElement(By.id("firstName")).sendKeys("Ana");
            driver.findElement(By.id("lastName")).sendKeys("Shughliashvili");
            driver.findElement(By.id("userEmail")).sendKeys("ana@example.com");
            driver.findElement(By.xpath("//label[text()='Female']")).click();
            driver.findElement(By.id("userNumber")).sendKeys("5551234567");
            driver.findElement(By.id("dateOfBirthInput")).click();
            driver.findElement(By.cssSelector(".react-datepicker__year-select")).sendKeys("1999");
            driver.findElement(By.cssSelector(".react-datepicker__month-select")).sendKeys("March");
            driver.findElement(By.xpath("//div[text()='15']")).click();

            /*
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
*/

            driver.findElement(By.id("subjectsInput")).sendKeys("Maths");
            driver.findElement(By.xpath("//div[contains(text(),'Maths')]")).click();
            driver.findElement(By.xpath("//label[text()='Music']")).click();




            driver.findElement(By.id("currentAddress")).sendKeys("Tbilisi, Georgia");
            driver.findElement(By.id("submit")).click();


            WebElement modal = driver.findElement(By.className("modal-content"));
            Assert.assertTrue(modal.isDisplayed(), "Popup is not displayed");



            String formData = modal.getText();
            Assert.assertTrue(formData.contains("Ana"), "Name not found");
            Assert.assertTrue(formData.contains("Shughliashvili"), "Last name not found");
            Assert.assertTrue(formData.contains("ana@example.com"), "Email not found");
            Assert.assertTrue(formData.contains("Female"), "Gender not found");
            Assert.assertTrue(formData.contains("591003333"), "Phone not found");
            Assert.assertTrue(formData.contains("Tbilisi, Georgia"), "Address not found");

 /*
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
*/


        }
    }


