package Day22OfYoutubeExamples;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotationDemo2 {
    @BeforeClass
    public void login(){
        System.out.println("login...");
    }
    @AfterClass
    public void logout(){
        System.out.println("logout..");
    }
    @Test(priority=1)
    public void search(){
        System.out.println("Searching...");
    }
    @Test(priority=2)
    public void advanceSearch(){
        System.out.println("Advanced Search...");
    }

}
