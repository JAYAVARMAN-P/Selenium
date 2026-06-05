package Day22OfYoutubeExamples;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class AssertionsDemo {
    @Test
    void title(){
        String title1="OpenDemo1";
        String title2="OpenDemo2";
        if(title1.equals(title2)){
            System.out.println("Test passed");
            Assert.assertTrue(true);
        }else{
            System.out.println("Test failed");
            Assert.assertTrue(false);


        }
        //Assert.assertEquals(title1,title2);
    }
}
