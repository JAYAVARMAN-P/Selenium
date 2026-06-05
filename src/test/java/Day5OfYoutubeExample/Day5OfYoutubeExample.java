package Day5OfYoutubeExample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Day5OfYoutubeExample {
    public static void main(String[]args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/automation-practice-form");
        driver.manage().window().maximize();
        //locating the parent
        /*WebElement parent=driver.findElement(By.xpath("//div[contains(@class,'col-md-3')]/parent::div"));
        System.out.println("Parent is located "+parent.isDisplayed());
        System.out.println("Parent Element TagName "+parent.getTagName());
        System.out.println("Parent class attribute "+parent.getAttribute("class"));*/

        //locating child element
        /*WebElement child=driver.findElement(By.xpath("//div[contains(@id,'genterWrapper')]/child::div"));
        System.out.println("Child is located "+child.isDisplayed());
        System.out.println("Child Element name "+child.getTagName());
        System.out.println("Child class attribute "+child.getAttribute("class"));*/

        //locating grand children
        /*WebElement grandChildren=driver.findElement(By.xpath("//form[@id='userForm']/descendant::div[contains(@class,'col-md-3')]"));
        System.out.println("GrandChildren is located "+grandChildren.isDisplayed());
        System.out.println("GrandChildren ELement name "+grandChildren.getTagName());
        System.out.println("Class name of grandChildren "+grandChildren.getAttribute("class"));*/

        //locating ancstor element
        /*WebElement anscestor=driver.findElement(By.xpath("//div[contains(@class,'col-md-3')]/ancestor::form[@id='userForm']"));
        System.out.println("Ancestor is located "+anscestor.isDisplayed());
        System.out.println("Ancestor TagName "+anscestor.getTagName());
        System.out.println("Id of ancestor "+anscestor.getAttribute("id"));*/

        //locating following element
        /*WebElement followingElement=driver.findElement(By.xpath("//input[@id='firstName']/following::input"));
        System.out.println("FollowingElement is located "+followingElement.isDisplayed());
        System.out.println("FollowingElement TagName "+followingElement.getTagName());
        System.out.println("FollowingElement id "+followingElement.getAttribute("id"));*/

        //locating preceding element
        /*WebElement preceding=driver.findElement(By.xpath("//input[@id='lastName']/preceding::input"));
        System.out.println("Preceding Element is located "+preceding.isDisplayed());
        System.out.println("Preceding TagName "+preceding.getTagName());
        System.out.println("Preceding id "+preceding.getAttribute("id"));*/

        //locating following-sibling
        /*WebElement followingSibling=driver.findElement(By.xpath("//h1[contains(@class,'text-center')]/following-sibling::h5"));
        System.out.println("Following-sibling is located "+followingSibling.isDisplayed());
        System.out.println("Following-sibling TagName "+followingSibling.getTagName());
        System.out.println("Following-sibling "+followingSibling.getAttribute("//h5[text()='Student Registration Form']"));*/

        //locating preceding-sibling
        /*WebElement precedingSibling=driver.findElement(By.xpath("//h5[text()='Student Registration Form']/preceding-sibling::h1"));
        System.out.println(precedingSibling.isDisplayed());
        System.out.println(precedingSibling.getTagName());
        System.out.println(precedingSibling.getAttribute("class"));*/


    }
}
