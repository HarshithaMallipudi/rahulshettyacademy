package samplerahulshetty.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class landingpage {
    WebDriver driver;
    public landingpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "userEmail")
    WebElement email;

    @FindBy(id = "userPassword")
    WebElement password;

    @FindBy(name = "login")
    WebElement button;

    public void LoginApplication(String name, String pass)
    {
        email.sendKeys(name);
        password.sendKeys(pass);
        button.click();
    }

    public void goTo()
    {
        driver.get("https://www.rahulshettyacademy.com/client");
    }
}
