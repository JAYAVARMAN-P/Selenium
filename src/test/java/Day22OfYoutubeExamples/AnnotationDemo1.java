package Day22OfYoutubeExamples;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo1 {
    @BeforeMethod
    public void login(){
        System.out.println("Logging in");
    }

    @Test(priority = 1)
    public void search(){
        System.out.println("Searching..");
    }
    @AfterMethod
    public void logout(){
        System.out.println("Logout..");
    }

    @Test(priority=2)
    public void advSearch(){
        System.out.println("Advance search..");
    }

}
