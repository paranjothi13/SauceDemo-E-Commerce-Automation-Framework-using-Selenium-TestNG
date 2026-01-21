package ObjectRepo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericUtily.RetryAnalyzerImplementation;
public class CartPage {
    WebDriver d;
    WebDriverWait wait;
    private By cartBtn = By.className("shopping_cart_link");
    private By checkoutBtn = By.id("checkout");
    
    public CartPage(WebDriver d) {
        this.d= d;
        PageFactory.initElements(d, this);
        wait = new WebDriverWait(d, Duration.ofSeconds(10));
        this.d=d;
    }
    public void removeProduct(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name is empty. Check Excel data.");
        }

        String xpath =
            "//div[@class='inventory_item_name' and text()='" + productName + "']" +
            "/ancestor::div[@class='cart_item']//button[text()='Remove']";

        WebElement removeBtn = d.findElement(By.xpath(xpath));
        removeBtn.click();

        System.out.println("Removed product: " + productName);
    }
    public void goToCart() {
    	    wait.until(ExpectedConditions.presenceOfElementLocated(cartBtn));
    	    ((JavascriptExecutor) d).executeScript("arguments[0].click();",d.findElement(cartBtn));
    	    wait.until(ExpectedConditions.urlContains("cart.html"));
    }
    @Test(retryAnalyzer = RetryAnalyzerImplementation.class)
    public void checkOut() {
    	Assert.fail();
    	    WebElement checkout = wait.until( ExpectedConditions.presenceOfElementLocated(checkoutBtn));
    	    ((JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView(true);", checkout);
    	    ((JavascriptExecutor) d).executeScript("arguments[0].click();", checkout);
    	    wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
    	    System.out.println("Checkout page loaded");
    }
}
