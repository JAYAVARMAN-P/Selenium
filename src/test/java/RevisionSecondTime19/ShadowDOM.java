package RevisionSecondTime19;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ShadowDOM {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://dev.automationtesting.in/shadow-dom");
        driver.manage().window().maximize();
        SearchContext shadowRoot=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
        String element=shadowRoot.findElement(By.cssSelector("#shadow-element")).getText();
        System.out.println(element);

        SearchContext shadowRoot1=shadowRoot.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
        String nestedShadowElement=shadowRoot1.findElement(By.cssSelector("#nested-shadow-element")).getText();
        System.out.println(nestedShadowElement);

        SearchContext shadowRoot2=shadowRoot1.findElement(By.cssSelector("nested-shadow-dom")).getShadowRoot();
        String multiNestedShadow=shadowRoot2.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
        System.out.println(multiNestedShadow);

    }
}
