////package stepdefinitions;
////
////import org.junit.Assert;
////
////import io.cucumber.java.en.Given;
////import io.cucumber.java.en.Then;
////import io.cucumber.java.en.When;
////import pages.FlipkartPage;
////import utils.DriverFactory;
////
////public class FlipkartSteps {
////
////    FlipkartPage flipkartPage = new FlipkartPage(DriverFactory.getDriver());
////
////    @Given("user launches Flipkart website")
////    public void user_launches_flipkart_website() {
////        flipkartPage.openFlipkart();
////    }
////
////    @When("user searches for {string}")
////    public void user_searches_for(String product) throws InterruptedException {
////        flipkartPage.searchMobile(product);
////    }
////
////    @When("user applies Apple and Google brand filters")
////    public void user_applies_apple_and_google_brand_filters() throws InterruptedException {
////        flipkartPage.applyAppleAndGoogleFilters();
////    }
////
////    @When("user applies max price filter 20000")
////    public void user_applies_max_price_filter_20000() throws InterruptedException {
////        flipkartPage.applyPriceFilter();
////    }
////
////    @When("user clicks the first available product")
////    public void user_clicks_the_first_available_product() throws InterruptedException {
////        flipkartPage.clickFirstProduct();
////    }
////
////    @Then("product page should open successfully")
////    public void product_page_should_open_successfully() {
////        Assert.assertTrue(flipkartPage.isProductPageOpened());
////    }
////}
//
//
//package stepdefinitions;
//
//import org.junit.Assert;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import pages.FlipkartPage;
//import utils.DriverFactory;
//
//public class FlipkartSteps {
//
//    FlipkartPage flipkartPage = new FlipkartPage(DriverFactory.getDriver());
//
//    @Given("user launches Flipkart website")
//    public void user_launches_flipkart_website() {
//        flipkartPage.openFlipkart();
//    }
//
//    @When("user searches for {string}")
//    public void user_searches_for(String product) throws InterruptedException {
//        flipkartPage.searchMobile(product);
//    }
//
//    @When("user applies Apple and Motorola brand filters")
//    public void user_applies_apple_and_motorola_brand_filters() throws InterruptedException {
//        flipkartPage.applyAppleAndMotorolaFilters();
//    }
//
//    @When("user applies max price filter 20000")
//    public void user_applies_max_price_filter_20000() throws InterruptedException {
//        flipkartPage.applyPriceFilter();
//    }
//
//    @When("user clicks the first available product")
//    public void user_clicks_the_first_available_product() throws InterruptedException {
//        flipkartPage.clickFirstProduct();
//    }
//
//    @Then("product page should open successfully")
//    public void product_page_should_open_successfully() {
//        Assert.assertTrue(flipkartPage.isProductPageOpened());
//    }
//}



package stepdefinitions;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FlipkartPage;
import utils.DriverFactory;

public class FlipkartSteps {

    FlipkartPage flipkartPage = new FlipkartPage(DriverFactory.getDriver());

    @Given("user launches Flipkart website")
    public void user_launches_flipkart_website() {
        flipkartPage.openFlipkart();
    }

    @When("user searches for {string}")
    public void user_searches_for(String product) throws InterruptedException {
        flipkartPage.searchMobile(product);
    }

    @When("user applies Apple and Motorola brand filters")
    public void user_applies_apple_and_motorola_brand_filters() throws InterruptedException {
        flipkartPage.applyAppleAndMotorolaFilters();
    }

    @When("user applies max price filter 20000")
    public void user_applies_max_price_filter_20000() throws InterruptedException {
        flipkartPage.applyPriceFilter();
    }

    @When("user clicks the first available product")
    public void user_clicks_the_first_available_product() throws InterruptedException {
        flipkartPage.clickFirstProduct();
    }

    @Then("product page should open successfully")
    public void product_page_should_open_successfully() {
        Assert.assertTrue(flipkartPage.isProductPageOpened());
    }
}