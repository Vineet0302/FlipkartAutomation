package hooks;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverFactory;

public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp() {
        logger.info("Launching browser...");
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();

        if (scenario.isFailed() && driver != null) {
            logger.error("Scenario failed: " + scenario.getName());
            takeScreenshot(driver, scenario.getName());
        }

        logger.info("Closing browser...");
        DriverFactory.quitDriver();
    }

    private void takeScreenshot(WebDriver driver, String scenarioName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File screenshotDir = new File("screenshots");
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String fileName = "screenshots/" + scenarioName.replaceAll(" ", "_") + ".png";
            Files.copy(src.toPath(), Paths.get(fileName));
            logger.info("Screenshot saved: " + fileName);

        } catch (IOException e) {
            logger.error("Unable to capture screenshot: " + e.getMessage());
        }
    }
}