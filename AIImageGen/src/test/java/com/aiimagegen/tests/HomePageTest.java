package com.aiimagegen.tests;

import com.ai.imagegen.driver.DriverFactory;
import com.aiimagegen.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.*;

public class HomePageTest {

    HomePage home;

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        home = new HomePage();
    }

    @Test
    public void aiImageGenerationTest() throws InterruptedException {
        home.open("https://deepai.org/machine-learning-model/text2img");
        home.enterPrompt("Cute cat sitting on a sofa");
        home.clickGenerate();

        Thread.sleep(5000);

        Assert.assertTrue(home.isImageDisplayed(), "Generated image not visible");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
