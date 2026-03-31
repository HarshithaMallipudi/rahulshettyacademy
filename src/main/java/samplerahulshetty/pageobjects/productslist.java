package samplerahulshetty.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v85.page.Page;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import samplerahulshetty.abstraction.abstraction;

import java.util.List;

public class productslist extends abstraction
{
    WebDriver driver;
    public productslist(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver , this);
    }
    @FindBy(css = ".card")
    List<WebElement> products;

    @FindBy(css = ".ng-animating")
    WebElement spinner;

    By product = By.cssSelector(".card");
    By Addcart = By.cssSelector(".card-body button:last-of-type");
    By toast = By.cssSelector("#toast-container");

    public List<WebElement> listOfProducts()
    {
        listWaits(product);
        return products;
    }

    public WebElement getProductByName(String productName)
    {
        WebElement prod = listOfProducts().stream().filter(product->
                product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
          return prod;
    }

    public void addToCart(String productName)
    {
        WebElement prod = getProductByName(productName);
        prod.findElement(Addcart).click();
        listWaits(toast);
        waitDisappear(spinner);

    }

}
