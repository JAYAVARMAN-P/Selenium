package Day26OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageObjectModelDemo {
    WebDriver driver;
    public PageObjectModelDemo(WebDriver driver){
        this.driver=driver;
    }
    By username=By.xpath("//input[@placeholder='Username']");
    By password=By.xpath("//input[@placeholder='Password']");
    By login=By.xpath("//button[@type='submit']");


    public void setUsername(String name){
        driver.findElement(username).sendKeys(name);
    }
    public void setPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }
    public void setLogin(){
        driver.findElement(login).click();
    }
}
