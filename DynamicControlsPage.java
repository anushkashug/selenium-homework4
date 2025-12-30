package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControlsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By enableButton = By.xpath("//button[text()='Enable']");
    private By inputField = By.xpath("//input[@type='text']");

    public DynamicControlsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    @Step("Open Dynamic Controls page")
    public void open() {
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");
    }

    @Step("Click Enable button")
    public void clickEnable() {
        driver.findElement(enableButton).click();
    }

    @Step("Wait until button text changes to Disable")
    public String waitForDisableText() {
        WebElement button = driver.findElement(enableButton);
        wait.until(ExpectedConditions.textToBePresentInElement(button, "Disable"));
        return button.getText();
    }

    @Step("Enter text into input field: {text}")
    public void enterText(String text) {
        driver.findElement(inputField).sendKeys(text);
    }

    @Step("Clear input field")
    public void clearInput() {
        driver.findElement(inputField).clear();
    }
}

