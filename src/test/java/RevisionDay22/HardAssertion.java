package RevisionDay22;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
    @Test
    public void hardassert(){
        Assert.assertEquals("Hello","Hello");
        Assert.assertEquals(1,1);
        Assert.assertTrue(true);
        Assert.fail();
    }
}
