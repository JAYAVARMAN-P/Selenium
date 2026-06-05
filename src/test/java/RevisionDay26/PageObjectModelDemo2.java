package RevisionDay26;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageObjectModelDemo2 {
    WebDriver driver;
    public PageObjectModelDemo2(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath="//input[@placeholder='Username']")
    WebElement username;
    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement password;
    @FindBy(xpath="//button[@type='submit']")
    WebElement loginButton;
    public void setUsername(String user){
        username.sendKeys(user);
    }
    public void setPassword(String pass){
        password.sendKeys(pass);
    }
    public void setLoginButton(){
        loginButton.click();
    }


}
