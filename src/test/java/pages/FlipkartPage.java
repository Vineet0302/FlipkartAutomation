//
//package pages;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Set;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.StaleElementReferenceException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.Select;
//
//public class FlipkartPage {
//
//    WebDriver driver;
//
//    public FlipkartPage(WebDriver driver) {
//        this.driver = driver;
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    }
//
//    // Search box
//    By searchBox = By.name("q");
//
//    // Brand section
//    By brandSection = By.xpath("//div[text()='Brand']");
//    By brandMoreBtn = By.xpath("//div[text()='Brand']/following::span[text()='MORE'][1]");
//
//    // Brand locators
//    By appleBrand = By.xpath("//div[@title='Apple']//label");
//    By motorolaBrand = By.xpath("//div[@title='MOTOROLA']//label");
//
//    // Max price dropdown
//    By maxPriceDropdown = By.xpath("(//select)[2]");
//
//    // Product titles after filtering
//    By productTitles = By.xpath("//div[contains(@class,'KzDlHZ') or contains(@class,'_4rR01T')]");
//
//    public void openFlipkart() {
//        driver.get("https://www.flipkart.com");
//    }
//
//    public void searchMobile(String item) throws InterruptedException {
//        WebElement search = driver.findElement(searchBox);
//        search.clear();
//        search.sendKeys(item);
//        search.sendKeys(Keys.ENTER);
//        Thread.sleep(5000);
//    }
//
//    public void applyAppleAndMotorolaFilters() throws InterruptedException {
//        openBrandSectionIfNeeded();
//
//        clickBrand(appleBrand, "Apple");
//        Thread.sleep(4000);
//
//        clickBrand(motorolaBrand, "Motorola");
//        Thread.sleep(5000);
//    }
//
//    private void openBrandSectionIfNeeded() throws InterruptedException {
//        try {
//            WebElement brand = driver.findElement(brandSection);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", brand);
//            Thread.sleep(1000);
//        } catch (Exception e) {
//            System.out.println("Brand section not found directly.");
//        }
//
//        try {
//            WebElement more = driver.findElement(brandMoreBtn);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", more);
//            Thread.sleep(2000);
//        } catch (Exception e) {
//            System.out.println("Brand MORE button not present or already expanded.");
//        }
//    }
//
//    private void clickBrand(By locator, String brandName) throws InterruptedException {
//        try {
//            WebElement brandElement = driver.findElement(locator);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", brandElement);
//            Thread.sleep(1000);
//
//            try {
//                brandElement.click();
//            } catch (Exception e) {
//                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", brandElement);
//            }
//
//            System.out.println(brandName + " brand selected");
//
//        } catch (StaleElementReferenceException e) {
//            WebElement brandElement = driver.findElement(locator);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", brandElement);
//            Thread.sleep(1000);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", brandElement);
//            System.out.println(brandName + " brand selected after refresh");
//        }
//    }
//
//    public void applyPriceFilter() throws InterruptedException {
//        try {
//            WebElement maxDropdownElement = driver.findElement(maxPriceDropdown);
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", maxDropdownElement);
//            Thread.sleep(1000);
//
//            Select maxDropdown = new Select(maxDropdownElement);
//
//            try {
//                maxDropdown.selectByVisibleText("₹20000");
//            } catch (Exception e) {
//                List<WebElement> options = maxDropdownElement.findElements(By.tagName("option"));
//                for (WebElement option : options) {
//                    String text = option.getText().trim();
//                    if (text.contains("20000")) {
//                        option.click();
//                        break;
//                    }
//                }
//            }
//
//            System.out.println("Max price set to 20000");
//            Thread.sleep(5000);
//
//        } catch (Exception e) {
//            System.out.println("Unable to apply max price filter 20000");
//            e.printStackTrace();
//        }
//    }
//
//    
//    public void clickFirstProduct() throws InterruptedException {
//        String mainWindow = driver.getWindowHandle();
//
//        Thread.sleep(5000);
//
//        // full product cards
//        List<WebElement> products = driver.findElements(By.xpath("//div[@data-id]"));
//        System.out.println("Product cards found after filtering: " + products.size());
//
//        WebElement firstProduct = null;
//
//        for (WebElement product : products) {
//            if (product.isDisplayed()) {
//                firstProduct = product;
//                break;
//            }
//        }
//
//        if (firstProduct == null) {
//            throw new RuntimeException("No product card found after applying filters.");
//        }
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});", firstProduct);
//        Thread.sleep(1500);
//
//        try {
//            firstProduct.click();
//        } catch (Exception e) {
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProduct);
//        }
//
//        Thread.sleep(4000);
//
//        Set<String> windows = driver.getWindowHandles();
//        for (String win : windows) {
//            if (!win.equals(mainWindow)) {
//                driver.switchTo().window(win);
//                break;
//            }
//        }
//
//        System.out.println("Current page after click: " + driver.getCurrentUrl());
//    }
//
//    public boolean isProductPageOpened() {
//        return driver.getCurrentUrl().contains("flipkart");
//    }
//}



package pages;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FlipkartPage {

    WebDriver driver;
    private static final Logger logger = LogManager.getLogger(FlipkartPage.class);

    public FlipkartPage(WebDriver driver) {
        this.driver = driver;
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Search box
    By searchBox = By.name("q");

    // Brand section
    By brandSection = By.xpath("//div[text()='Brand']");
    By brandMoreBtn = By.xpath("//div[text()='Brand']/following::span[text()='MORE'][1]");

    // Brand filters
    By appleBrand = By.xpath("//div[@title='Apple']//label");
    By motorolaBrand = By.xpath("//div[@title='MOTOROLA']//label");

    // Price dropdown (max)
    By maxPriceDropdown = By.xpath("(//select)[2]");

    // Product titles
    By productTitles = By.xpath("//div[contains(@class,'KzDlHZ') or contains(@class,'_4rR01T')]");

    public void openFlipkart() {
        logger.info("Opening Flipkart website");
        driver.get("https://www.flipkart.com");
    }

    public void searchMobile(String item) throws InterruptedException {
        logger.info("Searching for product: " + item);
        WebElement search = driver.findElement(searchBox);
        search.clear();
        search.sendKeys(item);
        search.sendKeys(Keys.ENTER);
        Thread.sleep(5000);
    }

    public void applyAppleAndMotorolaFilters() throws InterruptedException {
        logger.info("Applying Apple and Motorola brand filters");
        openBrandSectionIfNeeded();

        clickBrand(appleBrand, "Apple");
        Thread.sleep(4000);

        clickBrand(motorolaBrand, "Motorola");
        Thread.sleep(5000);
    }

    private void openBrandSectionIfNeeded() throws InterruptedException {
        try {
            WebElement brand = driver.findElement(brandSection);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", brand);
            Thread.sleep(1000);
        } catch (Exception e) {
            logger.info("Brand section not found directly");
        }

        try {
            WebElement more = driver.findElement(brandMoreBtn);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", more);
            logger.info("Clicked MORE in Brand filter");
            Thread.sleep(2000);
        } catch (Exception e) {
            logger.info("Brand MORE button not present or already expanded");
        }
    }

    private void clickBrand(By locator, String brandName) throws InterruptedException {
        try {
            WebElement brandElement = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", brandElement);
            Thread.sleep(1000);

            try {
                brandElement.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", brandElement);
            }

            logger.info(brandName + " brand selected");

        } catch (StaleElementReferenceException e) {
            WebElement brandElement = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", brandElement);
            Thread.sleep(1000);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", brandElement);

            logger.info(brandName + " brand selected after refresh");
        }
    }

    public void applyPriceFilter() throws InterruptedException {
        logger.info("Applying max price filter: 20000");

        try {
            WebElement maxDropdownElement = driver.findElement(maxPriceDropdown);
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", maxDropdownElement);
            Thread.sleep(1000);

            Select maxDropdown = new Select(maxDropdownElement);

            try {
                maxDropdown.selectByVisibleText("₹20000");
            } catch (Exception e) {
                List<WebElement> options = maxDropdownElement.findElements(By.tagName("option"));
                for (WebElement option : options) {
                    String text = option.getText().trim();
                    if (text.contains("20000")) {
                        option.click();
                        break;
                    }
                }
            }

            logger.info("Max price set to 20000");
            Thread.sleep(5000);

        } catch (Exception e) {
            logger.error("Unable to apply max price filter 20000");
            throw e;
        }
    }

    public void clickFirstProduct() throws InterruptedException {
      String mainWindow = driver.getWindowHandle();

      Thread.sleep(5000);

      // full product cards
      List<WebElement> products = driver.findElements(By.xpath("//div[@data-id]"));
      System.out.println("Product cards found after filtering: " + products.size());

      WebElement firstProduct = null;

      for (WebElement product : products) {
          if (product.isDisplayed()) {
              firstProduct = product;
              break;
          }
      }

      if (firstProduct == null) {
          throw new RuntimeException("No product card found after applying filters.");
      }

      ((JavascriptExecutor) driver).executeScript(
              "arguments[0].scrollIntoView({block:'center'});", firstProduct);
      Thread.sleep(1500);

      try {
          firstProduct.click();
      } catch (Exception e) {
          ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProduct);
      }

      Thread.sleep(4000);

      Set<String> windows = driver.getWindowHandles();
      for (String win : windows) {
          if (!win.equals(mainWindow)) {
              driver.switchTo().window(win);
              break;
          }
      }

      System.out.println("Current page after click: " + driver.getCurrentUrl());
  }
    public boolean isProductPageOpened() {
        boolean result = driver.getCurrentUrl().contains("flipkart");
        logger.info("Product page opened status: " + result);
        return result;
    }
}