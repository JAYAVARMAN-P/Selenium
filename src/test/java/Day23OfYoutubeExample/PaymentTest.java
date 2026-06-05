package Day23OfYoutubeExample;

import org.testng.annotations.Test;

public class PaymentTest {
    @Test(priority = 1,groups={"sanity","regression","functional"})
    public void payInRupees(){
        System.out.println("Pay in cash");
    }
    @Test(priority = 2,groups={"sanity","regression","functional"})
    public void payInDollars(){
        System.out.println("pay in dollar");
    }
}
