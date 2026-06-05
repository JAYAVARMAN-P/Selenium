package RevisionDay22;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionDemo {
    @Test
    public void assertion(){
        String expectedTitle="Hello";
        String actualTitle="Hello!";
        if(expectedTitle.equals(actualTitle)){
            System.out.println("Test passed...");
            Assert.assertTrue(true);
        }else{
            System.out.println("Test failed...");
            Assert.assertTrue(false);
        }
        Assert.assertEquals(expectedTitle,actualTitle);
    }
}
