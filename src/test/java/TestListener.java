import org.example.util.ScreenshotUtil;
import org.example.base.WebDriverFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class TestListener implements ITestListener {


    @Override
    public void onTestStart(ITestResult result) { }


    @Override
    public void onTestSuccess(ITestResult result) { }


    @Override
    public void onTestFailure(ITestResult result) {
        try {
            String testName = result.getMethod().getMethodName();
            String path = ScreenshotUtil.takeScreenshot(WebDriverFactory.getDriver(), testName);
            System.out.println("Screenshot saved to: " + path);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void onTestSkipped(ITestResult result) { }


    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) { }


    @Override
    public void onStart(ITestContext context) { }


    @Override
    public void onFinish(ITestContext context) { }
}