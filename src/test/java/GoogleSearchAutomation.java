import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class GoogleSearchAutomation {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.google.com");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebElement logo = driver.findElement(By.className("lnXdpd"));
            if (logo.isDisplayed()) {
                System.out.println("Google logo verified");
            }
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("Cognizant");
            long startTime = System.currentTimeMillis();
            searchBox.submit();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            WebElement results = driver.findElement(By.id("result-stats"));
            long endTime = System.currentTimeMillis();
            String resultText = results.getText();
            long totalTime = endTime - startTime;
            System.out.println("Search Results: " + resultText);
            System.out.println("Transaction Time: " + totalTime + " ms");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 8. Close browser
            driver.quit();
        }
    }
}