package com.anashughliashvili.tests;

package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverInfo;
import pages.DynamicControlsPage;
import pages.DragAndDropPage;
import utils.DriverFactory;

@Epic("Homework Project")
@Feature("Commands Test with POM and Allure")
public class CommandsTest {

    private WebDriver driver;
    private DynamicControlsPage dynamicPage;
    private DragAndDropPage dragPage;

    @BeforeEach
    void setup() {
        WebDriverInfo DriverFactory;
        driver = DriverFactory.createDriver();
        dynamicPage = new DynamicControlsPage(driver);
        dragPage = new DragAndDropPage(driver);
    }

    @Test
    @Story("Enable input and verify text")
    @Severity(SeverityLevel.CRITICAL)
    void dynamicControlsTest() {
        dynamicPage.open();
        dynamicPage.clickEnable();

        Assertions.assertEquals(
                "Disable",
                dynamicPage.waitForDisableText(),
                "Button text should change to Disable"
        );

        dynamicPage.enterText("Bootcamp");
        dynamicPage.clearInput();
    }

    @Test
    @Story("Verify drag and drop alignment")
    @Severity(SeverityLevel.NORMAL)
    void dragAndDropTest() {
        dragPage.open();
        Assertions.assertTrue(dragPage.areColumnsAligned(),
                "Columns A and B should be aligned");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    private record DragAndDropPage(WebDriver driver) {
    }
}
