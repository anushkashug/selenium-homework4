package com.anashughliashvili.tests;

package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DragAndDropPage {

    private WebDriver driver;

    private By columnA = By.id("column-a");
    private By columnB = By.id("column-b");

    public DragAndDropPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open Drag and Drop page")
    public void open() {
        driver.get("http://the-internet.herokuapp.com/drag_and_drop");
    }

    @Step("Check if columns A and B are aligned")
    public boolean areColumnsAligned() {
        WebElement a = driver.findElement(columnA);
        WebElement b = driver.findElement(columnB);
        return a.getLocation().getY() == b.getLocation().getY();
    }
}
