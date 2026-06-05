package RevisionDay19;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ShadowDom {
    public static void main(String[]args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://dev.automationtesting.in/shadow-dom");
        driver.manage().window().maximize();
        SearchContext shadowRoot1=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        Thread.sleep(1000);
        String shadowElement=shadowRoot1.findElement(By.cssSelector("#shadow-element")).getText();
        System.out.println(shadowElement);
        SearchContext shadowRoot2=shadowRoot1.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
        String nestedShadowElement2=shadowRoot2.findElement(By.cssSelector("#nested-shadow-element")).getText();
        System.out.println(nestedShadowElement2);
        SearchContext shadowRoot3=shadowRoot2.findElement(By.cssSelector("nested-shadow-dom")).getShadowRoot();
        String nestedShadowElement3=shadowRoot3.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
        System.out.println(nestedShadowElement3);

        SearchContext multiNestedShadow=shadowRoot1.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot()
                .findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
        Thread.sleep(1000);
        String multi=multiNestedShadow.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
        System.out.println(multi);


    }
}
