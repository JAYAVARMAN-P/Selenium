package Day22OfYoutubeExample2;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Class3 {
    @Test
    public void pqr(){
        System.out.println("This is pqr from class3");
    }
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("This is BeforeSuite Method");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("This is AfterSuite method");
    }
}
