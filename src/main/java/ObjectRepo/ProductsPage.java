package ObjectRepo;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
public class ProductsPage {
	WebDriver d;
	@FindBy(xpath="//select[@class='product_sort_container']")
	private WebElement nameDd;
    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;
    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElement> addToCartButtons;
    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;
    @FindBy(xpath = "//button[text()='Remove']")
    private List<WebElement> removeBtns;
	public ProductsPage(WebDriver d) {
		PageFactory.initElements(d,this);
		this.d=d;
	}
	 public void addProductByName(String products) {
	        for (int i = 0; i < productNames.size(); i++) {
	            if (productNames.get(i).getText().equalsIgnoreCase(products)) {
	                addToCartButtons.get(i).click();
	                break;
	            }
	        }
	    }
	 public void removeProductByName(String productName) {
		    for (int i = 0; i < productNames.size(); i++) {
		        if (productNames.get(i).getText().equalsIgnoreCase(productName)) {
		            removeBtns.get(i).click();
		            System.out.println("Removed product: " + productName);
		            break;
		        }
		    }
		}

	    public void addMultipleProducts(List<String> products) {
	        for (String product : products) {
	        	addProductByName(product);
	        }
	        }
	        public void sortByVisibleText(String value){
	            new Select(nameDd).selectByVisibleText(value);
	        }

public void addProductByNames(ArrayList<String> productsFromExcel) {
	    for (String product : productsFromExcel) {
	        WebElement addToCartBtn = d.findElement(
	            By.xpath("//div[text()='" + product + "']/ancestor::div[@class='inventory_item']//button")
	        );
	        if (addToCartBtn.getText().equalsIgnoreCase("Add to cart")) {
	            addToCartBtn.click();
	            System.out.println("Clicked Add to Cart for: " + product);
	        }
	    }
	}

	    }