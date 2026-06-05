package RevisionDay2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Locators {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        //id
        driver.findElement(By.id("small-searchterms")).sendKeys("Mac");
        //name
        //driver.findElement(By.xpath("//button[@class='button-1 search-box-button']")).click();
        //linktext
        //driver.findElement(By.linkText("Electronics")).click();
        //paritalLinkText
        //driver.findElement(By.partialLinkText("Appar")).click();
        //className
        List<WebElement> totalItemBoxes=driver.findElements(By.className("item-box"));
        System.out.println(totalItemBoxes.size());
        List<WebElement> totalDivs=driver.findElements(By.tagName("div"));
        System.out.println(totalDivs.size());
        //driver.findElement(By.name("username")).sendKeys("Admin");
        //driver.findElement(By.name("password")).sendKeys("admin123");
        //driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button")).click();
        //driver.findElement(By.name("email")).sendKeys("varma@gmail.com");
        //driver.findElement(By.id("_R_66mkqsr9pb6amH1_")).sendKeys("varma!");
        //driver.findElement(By.class("x1ja2u2z x78zum5 x2lah0s x1n2onr6 xl56j7k x6s0dn4 xozqiw3 x1q0g3np x972fbf x10w94by x1qhh985 x14e42zd x9f619 xtvsq51 xqbgfmv xbe3n85 x7a1id4 x1d9i5bo x1xila8y x1bumbmr xc8cyl1")).click();
        //driver.findElement(By.partialLinkText("Forgotten")).click();
        //driver.findElement(By.linkText("Create new account")).click();
        /*driver.findElement(By.className("form-group"));
        List<WebElement> form=driver.findElements(By.className("form-control"));
        System.out.println(form.size());
        List<WebElement> inputs=driver.findElements(By.tagName("input"));
        System.out.println(inputs.size());*/
    }
}
