package Day22OfYoutubeExample2;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Class2 {
    @Test
    public void xyz(){
        System.out.println("This is xyz from class2");
    }
    @AfterTest
    public void afterTest(){
        System.out.println("This is AfterTest method");
    }
}
