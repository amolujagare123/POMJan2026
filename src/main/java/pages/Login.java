package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
   /* WebDriver driver;
    WebElement element = driver.findElement(By.xpath(""));*/

    @FindBy(xpath = "//input[@id='email']")
    public WebElement txtUsername;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement btnLogin;

    @FindBy(xpath = "//label[@for='email']")
    public WebElement lblEmail;

    @FindBy(xpath = "//label[@for='password']")
    public WebElement lblPassword;

    @FindBy (xpath = "//a[@class='btn btn-default']")
    public WebElement forgotPassword;

    public Login(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void setUsername(String username)
    {
        txtUsername.sendKeys(username);
    }

    public void setPassword(String password)
    {
        txtPassword.sendKeys(password);
    }

    public void clickLogin()
    {
        btnLogin.click();
    }

    public void clickForgotPassword()
    {
        forgotPassword.click();
    }
}
