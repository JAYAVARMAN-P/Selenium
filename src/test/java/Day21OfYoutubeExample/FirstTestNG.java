package Day21OfYoutubeExample;

import org.testng.annotations.Test;

public class FirstTestNG {
    @Test(priority=1)
    public void openApp(){
        System.out.println("App is opened");
    }
    @Test(priority=2)
    public void login(){
        System.out.println("logging in");
    }
    @Test(priority=3)
    public void logout(){
        System.out.println("logout");
    }

}
