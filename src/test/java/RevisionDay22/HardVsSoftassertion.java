package RevisionDay22;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftassertion {
    @Test
    public void harAssetion(){
        Assert.assertTrue(1==1);
        Assert.assertEquals("Hello","Hello");
        Assert.assertTrue(true);
        Assert.assertEquals(1,1);
        Assert.assertEquals(2,2);
    }
    @Test
    public void softAssertion(){
        SoftAssert sa=new SoftAssert();
        sa.assertEquals(2,2);
        sa.assertEquals(3,3);
        sa.assertTrue(true);
        sa.assertTrue(false);
    }
}