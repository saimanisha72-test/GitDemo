package Practise1.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Parentpackage.AbstractComponents.AbstractComponent;

public class ProductCatalog extends AbstractComponent {
	
	WebDriver driver;
	public ProductCatalog(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

    @FindBy(css=".mb-3")
    		//"//*[@class='card-body']/h5")
    List<WebElement> products;
    
    
    @FindBy(css=".ngx-spinner")
    WebElement spinner;
    By productsBy= By.cssSelector(".mb-3");
    By addToCart= By.cssSelector(".card-body button:last-of-type");
    By toastmessage=By.id("toast-container");
    
    
    public List<WebElement> getproductList() {
    	waitForElementToAppear(productsBy);
    	// System.out.println("list of" + products.size());
    	 //int items= products.size();
    	//for (int i=0; i<=items;i++) {
    		 // String s = products.get(i).getText();
    	      //  System.out.println("Text is: " + s);
    	//}
    	return products;
    	}
    
    
    public WebElement getproductByName(String productName) {
    	System.out.println("Product Name : "+ productName);
    	//WebElement prod= getproductList().stream().filter(product->
    	//product.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElse(null);
    	
    	WebElement prod= getproductList().stream().filter(product->
    	product.findElement(By.cssSelector("h5 b")).getText().equals(productName)).findFirst().orElse(null);
 
    	System.out.println(prod);
    		
    			        return prod; // or break or whatever
    			}
   
    	
    	//return prod;
    	
    //}
    
    public void addproductToCart(String productName) {
    	WebElement prod= getproductByName(productName);
    	System.out.println("add to cart"+ prod);
    	prod.findElement(addToCart).click();
    	waitForElementToAppear(toastmessage);
    	waitForElementToDisappear(spinner);
    }
}

    
       



