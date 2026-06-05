package RevisionSecondTime22;

import net.bytebuddy.implementation.auxiliary.MethodCallProxy;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseTest {
    @BeforeTest
    public void beforeTest(){
        System.out.println("Before Test method global...");
    }
    @AfterTest
    public void afterClass(){
        System.out.println("After Test global...");
        Assert.assertTrue(true);
    }
    @BeforeSuite
    public void beforeSuite(){
        System.out.println("THis is before suite");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println("This is after suite");
    }
}
