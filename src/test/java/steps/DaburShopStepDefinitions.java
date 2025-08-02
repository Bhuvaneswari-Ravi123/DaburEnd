package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.*;
import static org.junit.Assert.*;

import java.time.Duration;

public class DaburShopStepDefinitions {

    WebDriver driver = Hooks.driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    Actions actions = new Actions(driver);

    // LOCATORS
    By announcementBar = By.cssSelector(".announcement-bar__announcement");
    By announcementMessage = By.cssSelector(".announcement-bar__message span");
    By daburLogo = By.cssSelector("img[alt='Daburshop']");
    By trackOrderIcon = By.xpath("//p[@class='track-icon']");
    By bootstrapLogo = By.xpath("//img[@alt='Bootstrap']");
    By cartIcon = By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']");
    By accountIcon = By.xpath("//div[@class='in-icon-main']//account-icon//*[name()='svg']");
    By cartDrawerClose = By.xpath("//button[@class='drawer__close']//*[name()='svg']");
    By searchBox = By.cssSelector("input.rps-csb-input");
    By firstProduct = By.cssSelector("[id^='CardLink']");
    By firstProductImage = By.cssSelector("[id^='CardLink'] img");
    By bundleAddBtn = By.xpath("//*[@id='fordesktop_bundle']/div/button");
    By viewCartBtn = By.xpath("//*[@id='CartDrawer-viewcart']");
    By sortByDropdown = By.cssSelector("select[name='sort_by']"); // robust
    By categoryLabel = By.xpath("//label[@for='Filter-filter.p.t.category-1']");
    By categoryCheckbox = By.id("Filter-filter.p.t.category-1");
    By productGrid = By.cssSelector(".product-grid");
    By aboutUsLink = By.xpath("//a[contains(text(),'About Us')]");
    By contactUsLink = By.xpath("//a[contains(text(),'Contact Us')]");


    // === BACKGROUND ===
    @Given("the user is on the DaburShop homepage")
    public void open_homepage() {
        driver.get("https://www.daburshop.com/");
    }

    @Then("the DaburShop homepage should be loaded")
    public void verify_homepage_loaded() {
        assertTrue(driver.getTitle().toLowerCase().contains("dabur"));
    }

    // === LOGO ===
    @Then("the Dabur logo should be visible")
    public void dabur_logo_visible() {
        WebElement logo = driver.findElement(daburLogo);
        assertTrue(logo.isDisplayed());
    }

    @Then("the Dabur logo alt text should be correct")
    public void dabur_logo_alt() {
        String alt = driver.findElement(daburLogo).getAttribute("alt");
        assertEquals("Daburshop", alt);
    }

    @When("the user clicks the Dabur logo")
    public void click_dabur_logo() {
        wait.until(ExpectedConditions.elementToBeClickable(daburLogo)).click();
    }

    // === TRACK ORDER ===
    @When("the user clicks the Track Order icon")
    public void click_track_order() {
        wait.until(ExpectedConditions.elementToBeClickable(trackOrderIcon)).click();
    }

    @Then("the Track Order page should open")
    public void verify_track_order_page() {
        assertTrue(driver.getCurrentUrl().toLowerCase().contains("track"));
    }

    @When("the user clicks the Bootstrap logo to return home")
    public void click_bootstrap_logo() {
        wait.until(ExpectedConditions.elementToBeClickable(bootstrapLogo)).click();
    }

    // === ACCOUNT ===
    @When("the user clicks the Account icon")
    public void click_account_icon() {
        wait.until(ExpectedConditions.elementToBeClickable(accountIcon)).click();
    }

    @Then("the Account page or popup should open")
    public void verify_account_page() {
        assertTrue(driver.getCurrentUrl().contains("account")
                || driver.getPageSource().toLowerCase().contains("login"));
    }

    // === CART ===
    @When("the user clicks the Cart icon")
    public void click_cart_icon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    @Then("the Cart drawer should open")
    public void verify_cart_drawer() {
        assertTrue(driver.getPageSource().contains("Subtotal"));
    }

    @When("the user closes the Cart popup")
    public void close_cart_drawer() {
        wait.until(ExpectedConditions.elementToBeClickable(cartDrawerClose)).click();
    }

    // === ANNOUNCEMENT ===
    @Then("the announcement bar background color should be {string}")
    public void verify_announcement_bar_color(String expectedHex) {
        WebElement bar = driver.findElement(announcementBar);
        String bgColor = bar.getCssValue("background-color");
        String actualHex = Color.fromString(bgColor).asHex();
        assertEquals(expectedHex.toLowerCase(), actualHex.toLowerCase());
    }

    @Then("the announcement bar text should contain {string}")
    public void verify_announcement_text_contains(String expectedText) {
        String actualText = driver.findElement(announcementMessage).getText();
        assertTrue(actualText.toLowerCase().contains(expectedText.toLowerCase()));
    }

    // === SEARCH ===
    @Then("the search box should be enabled")
    public void search_box_enabled() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        assertTrue(input.isDisplayed());
        assertTrue(input.isEnabled());
    }

    @When("the user searches for {string}")
    public void search_for_term(String term) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        input.clear();
        input.sendKeys(term + Keys.ENTER);
        wait.until(ExpectedConditions.visibilityOfElementLocated(productGrid));
     
    
    }

    @Then("the Product page should be visible")
    public void verify_product_page() {
        assertTrue(driver.getCurrentUrl().contains("search"));
    }

  

    // === PRODUCT ===
    @When("the user clicks the first product")
    public void click_first_product() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }

    @Then("the product detail page should be visible")
    public void verify_product_detail_page() {
        assertTrue(driver.getCurrentUrl().contains("products"));
    }

    @When("the user clicks the bundle add button")
    public void click_bundle_add_button() {
        wait.until(ExpectedConditions.elementToBeClickable(bundleAddBtn)).click();
    }

    @When("the user clicks View Cart")
    public void click_view_cart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartBtn)).click();
    }

    // === SORT ===
    @Then("the Sort By dropdown should be enabled")
    public void sort_by_enabled() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productGrid));
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortByDropdown));
        assertTrue(dropdown.isDisplayed());
    }

    @When("the user selects {string} in Sort By")
    public void select_sort_by(String option) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortByDropdown));
        new Select(dropdown).selectByVisibleText(option);
    }

    @Then("the products should be sorted accordingly")
    public void verify_sorted() {
        assertTrue(driver.getCurrentUrl().contains("sort_by"));
    }

    // === FILTER ===
    @When("the user clicks the category filter checkbox")
    public void click_category_filter() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productGrid));
        WebElement label = wait.until(ExpectedConditions.elementToBeClickable(categoryLabel));
        label.click();
    }
 // === FOOTER ===

    @When("the user navigates back to the DaburShop homepage")
    public void navigate_back_home() {
        wait.until(ExpectedConditions.elementToBeClickable(daburLogo)).click();
    }

    @When("the user scrolls to the page bottom")
    public void scroll_to_footer() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    @When("the user clicks the About Us link")
    public void click_about_us_link() {
        wait.until(ExpectedConditions.elementToBeClickable(aboutUsLink)).click();
    }

    @Then("the About Us page should be visible")
    public void verify_about_us_page() {
        assertTrue(driver.getCurrentUrl().toLowerCase().contains("about"));
    }


}