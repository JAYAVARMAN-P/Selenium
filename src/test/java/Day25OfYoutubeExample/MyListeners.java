package Day25OfYoutubeExample;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener {
    public void onStart(ITestContext context){
        System.out.println("This is onStart... ");
    }
    public void onTestStart(ITestResult result){
        System.out.println("This is onTestStart...");
    }
    public void onTestSuccess(ITestResult result){
        System.out.println("This is ontest success...");
    }
    public void onTestFailure(ITestResult result){
        System.out.println("This is ontest failure...");
    }
    public void onTestSkipped(ITestResult result){
        System.out.println("This is on test skipped...");
    }
    public void onFinish(ITestContext context){
        System.out.println("On finish executed...");
    }

}
