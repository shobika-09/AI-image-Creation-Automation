package com.aiimagegen.pages;

import com.ai.imagegen.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver = DriverFactory.getDriver();

    // Correct locators based on your screenshots
    By promptBox = By.id("generate-textarea");
    By generateBtn = By.id("modelSubmitButton");
    By outputImage = By.id("main-image");  
    By downloadBtn = By.id("download-button");

    public void open(String url) {
        driver.get(url);
    }

    public void enterPrompt(String prompt) {
        driver.findElement(promptBox).clear();
        driver.findElement(promptBox).sendKeys(prompt);
    }

    public void clickGenerate() {
        driver.findElement(generateBtn).click();
    }

    public boolean isImageDisplayed() {
        return driver.findElement(outputImage).isDisplayed();
    }

    public void downloadImage() {
        driver.findElement(downloadBtn).click();
    }
}

