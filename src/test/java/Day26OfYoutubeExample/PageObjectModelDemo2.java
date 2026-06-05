package Day26OfYoutubeExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class PageObjectModelDemo2 {
    WebDriver driver;
    public PageObjectModelDemo2(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    //@FindBy(xpath = "//input[@placeholder='Username']")
    @FindBy(how = How.XPATH,using="//input[@placeholder='Username']")
    WebElement username;
    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement password;
    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(tagName ="a")
    List<WebElement> list;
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
