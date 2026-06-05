package Day23OfYoutubeExample;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
    @Test(priority = 1)
    void openapp(){
        Assert.assertTrue(true);
        System.out.println("Open app");
    }
    @Test(priority = 2,dependsOnMethods={"openapp"})
    void login(){
        Assert.assertTrue(true);
        System.out.println("login");
    }
    @Test(priority = 3,dependsOnMethods={"login"})
    void search(){
        Assert.assertTrue(true);
        System.out.println("Searching...");
    }
    @Test(priority = 4,dependsOnMethods={"search"})
    void advanceSearch(){
        Assert.assertTrue(true);
        System.out.println("Advance Search");
    }
    @Test(priority = 5,dependsOnMethods={"login"})
    void logout(){
        Assert.assertTrue(true);
        System.out.println("logout");
    }
}
