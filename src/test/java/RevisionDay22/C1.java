package RevisionDay22;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {
    @Test
    public void abc(){
        System.out.println("This is from abc");
    }
    @BeforeTest
    public void bt(){
        System.out.println("This is beforeTest method..");
    }
}
