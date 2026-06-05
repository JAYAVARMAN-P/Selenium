package Day22OfYoutubeExamples;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion {
   // @Test
    public void hard_assertion(){
        System.out.println("testing");
        System.out.println("testing..");
        Assert.assertEquals(1,2);
        System.out.println("Testing..");
        System.out.println("Testing...");
    }
    @Test
    void soft_assert(){
        System.out.println("soft assert");
        System.out.println("soft assert");
        SoftAssert sa=new SoftAssert();
        sa.assertEquals(1,2);
        System.out.println("soft assert");
        sa.assertAll();//mandatory
    }
}

