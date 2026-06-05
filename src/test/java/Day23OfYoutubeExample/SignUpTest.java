package Day23OfYoutubeExample;

import org.testng.annotations.Test;

public class SignUpTest {
    @Test(priority = 1,groups={"regression"})
    void signUpEmail(){
        System.out.println("Signup by email...");
    }
    @Test(priority = 2,groups={"regression"})
    void signUpFaceBook(){
        System.out.println("SignUp by facebook...");
    }
    @Test(priority=3,groups={"regression"})
    void signUpTwitter(){
        System.out.println("SignUp by twitter...");
    }
}
