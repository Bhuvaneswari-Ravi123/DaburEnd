package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DaburHomePage {
    WebDriver driver;
    WebDriverWait wait;

    public DaburHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Dabur logo
    By daburLogo = By.xpath("//img[@alt='Daburshop']");

    // Homepage check
    public boolean isPageLoaded() {
        return driver.getCurrentUrl().equalsIgnoreCase("https://www.daburshop.com/")
                || driver.getTitle().toLowerCase().contains("dabur");
    }

    // Track Order
    By trackOrderIcon = By.xpath("//p[@class='track-icon']");
    By bootstrapLogo = By.xpath("//img[@alt='Bootstrap']");

    public void clickTrackOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(trackOrderIcon)).click();
    }

    public void clickLogoToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(bootstrapLogo)).click();
    }

    // Account Icon
    By accountIcon = By.xpath("//div[@class='in-icon-main']//account-icon//*[name()='svg']");

    public void clickAccountIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(accountIcon)).click();
    }

    public void clickDaburLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(daburLogo)).click();
    }

    // Cart Icon
    By cartIcon = By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']");
    By cartCloseBtn = By.xpath("//button[@class='drawer__close']//*[name()='svg']");

    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public void closeCartPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(cartCloseBtn)).click();
    }

    // Search
    By searchBox = By.xpath("//input[contains(@class,'rps-csb-input')]");
    By searchButton = By.xpath("//button[@title='Search']//*[name()='svg']");
    By suggestionBox = By.xpath("//ul[contains(@class,'rps-csb-dropdown')]//li");

    public void searchProduct(String query) throws InterruptedException {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        input.click();
        input.sendKeys(query+Keys.ENTER);
        
        Thread.sleep(2000); // Wait for suggestions
    }

    public boolean isSuggestionVisible() {
        try {
            return driver.findElements(suggestionBox).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void clearSearchBox() {
        driver.findElement(searchBox).clear();
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}
