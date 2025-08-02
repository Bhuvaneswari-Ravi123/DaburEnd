package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    // 📌 Locators
    private By sortDropdown = By.id("SortBy");
    private By sortLowToHighOption = By.xpath("//select[@id='SortBy']/option[@value='price-ascending']");
    private By babyCareCategory = By.id("Filter-filter.p.t.category-1");
    private By firstProduct = By.xpath("//a[contains(@id,'CardLink')]");

    private By addToCartButton = By.xpath("//span[normalize-space()='Add to cart']");
    private By closeDrawerButton = By.xpath("//button[@class='drawer__close']//*[name()='svg']");
    private By cartIcon = By.xpath("//a[@id='cart-icon-bubble']//*[name()='svg']");
    private By viewCartButton = By.xpath("//a[@id='CartDrawer-viewcart']");

    // ✅ Actions

    public void selectSortByLowToHigh() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();
        Thread.sleep(500);
        wait.until(ExpectedConditions.elementToBeClickable(sortLowToHighOption)).click();
        Thread.sleep(2000);
    }

    public void applyBabyCareFilter() throws InterruptedException {
        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(babyCareCategory));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkbox);
        Thread.sleep(300);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
        Thread.sleep(1800);
    }

    public void clickFirstProduct() throws InterruptedException {
        WebElement productCard = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", productCard);
        productCard.click();
        Thread.sleep(2000);
    }

    public void addToCart() throws InterruptedException {
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        addBtn.click();
        Thread.sleep(2000);
    }

    public void closeDrawer() throws InterruptedException {
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(closeDrawerButton));
        closeBtn.click();
        Thread.sleep(1000);
    }

    public void openCartDrawer() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        Thread.sleep(1200);
    }

    public void viewCartPage() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartButton)).click();
        Thread.sleep(1500);
    }

    public void scrollBy(int px) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0," + px + ")");
    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0);");
    }
}
