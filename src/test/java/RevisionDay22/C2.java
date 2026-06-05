package RevisionDay22;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {
    @Test
    public void xyz(){
        System.out.println("This is from xyz");
    }
    @AfterTest
    public void af(){
        System.out.println("This is after test method..");
    }
}
