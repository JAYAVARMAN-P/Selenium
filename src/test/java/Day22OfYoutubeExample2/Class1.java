package Day22OfYoutubeExample2;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class1 {
    @Test
    void abc(){
        System.out.println("This is abc method from class1");
    }
    @BeforeTest
    void beforeTest(){
        System.out.println("This is BeforeTest method..");
    }
}
