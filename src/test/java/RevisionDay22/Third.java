package RevisionDay22;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Third {
    @Test
    public void pqr(){
        System.out.println("This is pqr from C3...");
    }
    @BeforeSuite
    public void bs(){
        System.out.println("This is before suite...");
    }
    @AfterSuite
    public void as(){
        System.out.println("This is after suite..");
    }

}
