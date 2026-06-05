package Day7OfYoutubeExample;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.function.Function;

public class Day7ofYoutubeExample {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();

        //fluentwait
        Wait<WebDriver> wait=new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(10))
                        .pollingEvery(Duration.ofSeconds(2))
                                .ignoring(NoSuchElementException.class);
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        WebElement password=wait.until(new Function<WebDriver,WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(By.xpath("//input[@placeholder='Password']"));
            }
        });
        password.sendKeys("admin123");



        Wait<WebDriver> fluentWait=new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);

        fluentWait.until(new Function<WebDriver,WebElement>(){
            public WebElement apply(WebDriver driver){
                return driver.findElement(By.xpath(""));
            }
        });
        //implicit wait
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //explicitwait
        /*WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        WebElement admin=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
        admin.sendKeys("Admin");
        WebElement password=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
        password.sendKeys("admin123");
        WebElement login=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        login.click();*/

        //fluentwait
    }
}
