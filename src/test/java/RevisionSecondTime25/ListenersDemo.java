package RevisionSecondTime25;

import org.testng.ITest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersDemo implements ITestListener {
    public void onStart(ITestContext context){
        System.out.println("Tests are started");
    }
    public void onTestStart(ITestResult result){
        System.out.println("@Test Method is started");
    }
    public void onTestSkipped(ITestResult result){
        System.out.println("Test method is skipped");
    }
    public void onTestSuccess(ITestResult result){
        System.out.println("Test method is successed");
    }
    public void onTestFailure(ITestResult result){
        System.out.println("Test method is failed");
    }

    public void onFinish(ITestContext context){
        System.out.println("All methods are executed");
    }



}
