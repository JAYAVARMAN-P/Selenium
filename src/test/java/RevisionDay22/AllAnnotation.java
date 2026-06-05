package RevisionDay22;

import org.testng.annotations.*;

public class AllAnnotation {
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("This is before suite");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("This is after suite");
    }
    @BeforeTest
    public void beforeTest(){
        System.out.println("This is before test...");
    }
    @AfterTest
    public void afterTest(){
        System.out.println("This is after test..");
    }
    @BeforeClass
    public void beforeclass(){
        System.out.println("This is before class...");
    }
    @AfterClass
    public void afterClass(){
        System.out.println("This is after class");
    }
    @BeforeMethod
    public void beforeMethod(){
        System.out.println("This is beforeMethod...");
    }
    @AfterMethod
    public void afterMethod(){
        System.out.println("This is afterMethod...");
    }
    @Test(priority=1)
    public void test1(){
        System.out.println("This is test1...");
    }
    @Test(priority = 2)
    public void test2(){
        System.out.println("This is test2...");
    }
}
