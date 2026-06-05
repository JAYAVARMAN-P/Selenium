package Day22OfYoutubeExamples;

import org.testng.annotations.*;

public class AllAnnotations {
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("This is BeforeSuite method...");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("This is AfterSuite method...");
    }
    @BeforeTest
    public void beforeTest(){
        System.out.println("This is BeforeTest method...");
    }
    @AfterTest
    public void afterTest(){
        System.out.println("This is AfterTest method...");
    }
    @BeforeClass
    public void beforeClass(){
        System.out.println("This is BeforeClass method...");
    }
    @AfterClass
    public void afterClass(){
        System.out.println("This is AfterClass method...");
    }
    @BeforeMethod
    public void beforeMethod(){
        System.out.println("This is BeforeMethod...");
    }
    @AfterMethod
    public void afterMethod(){
        System.out.println("This is AfterMethod...");
    }
    @Test(priority = 1)
    public void test1(){
        System.out.println("This is test1...");
    }
    @Test(priority = 2)
    public void test2(){
        System.out.println("This is test2...");
    }

}
