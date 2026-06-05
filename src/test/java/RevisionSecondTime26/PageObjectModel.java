package RevisionSecondTime26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageObjectModel {
    WebDriver driver;
    public PageObjectModel(WebDriver driver){
        this.driver=driver;
    }

    By userName=By.xpath("//input[@placeholder='Username']");
    By password=By.xpath("//input[@placeholder='Password']");
    By loginButton=By.xpath("//button[@type='submit']");


    public void setUserName(String name){
        driver.findElement(userName).sendKeys(name);
    }
    public void setPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }
    public void setLoginButton(){
        driver.findElement(loginButton).click();
    }

}
