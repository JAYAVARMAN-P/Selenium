package RevisionDay25;

import org.testng.ITest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {
    public void onStart(ITestContext context){
        System.out.println("Test execution started");
    }
    public void onTestStart(ITestResult result){
        System.out.println("test started");
    }
    public void onTestSuccess(ITestResult result){
        System.out.println("Test success");
    }
    public void onTestFailure(ITestResult result){
        System.out.println("Test failed");
    }
    public void onTestSkipped(ITestResult context){
        System.out.println("Test skipped");
    }
    public void onFinish(ITestContext context){
        System.out.println("Test executed");
    }

}
