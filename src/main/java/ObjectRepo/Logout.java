package ObjectRepo;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Logout {
    WebDriver driver;
    WebDriverWait wait;
    By menuBtn = By.id("react-burger-menu-btn");
    By logoutBtn = By.id("logout_sidebar_link");
    public Logout(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void logout() {
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(menuBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", menu);
        WebElement logout = wait.until(  ExpectedConditions.visibilityOfElementLocated(logoutBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logout);
        System.out.println("Logout successful");
    }
}
