package com.aiimagegen.stepdefinitions;

import com.ai.imagegen.driver.DriverFactory;
import com.aiimagegen.pages.HomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ImageSteps {

    HomePage home;

    @Given("user opens AI image generator page")
    public void user_opens_AI_image_generator_page() {
        DriverFactory.initDriver();
        home = new HomePage();
        home.open("https://deepai.org/machine-learning-model/text2img");
    }

    @When("user enters prompt {string}")
    public void user_enters_prompt(String prompt) {
        home.enterPrompt(prompt);
    }

    @When("user clicks generate button")
    public void user_clicks_generate_button() {
        home.clickGenerate();
    }

    @Then("user should see generated image")
    public void user_should_see_generated_image() throws InterruptedException {
        Thread.sleep(8000);
        Assert.assertTrue(home.isImageDisplayed(), "Generated image is not displayed");
    }

    @And("user downloads the image")
    public void user_downloads_image() throws InterruptedException {
        home.downloadImage();
        Thread.sleep(4000);   // wait for download
        DriverFactory.quitDriver();  // ✔ quit after download
    }


}
