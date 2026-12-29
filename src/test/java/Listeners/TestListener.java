
package Listeners;

import Base.BaseTest;
import Utils.LogUtils;
import Utils.ScreenshotUtils;
import com.aventstack.extentreports.*;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;
import Utils.ExtentManager;

public class TestListener implements ITestListener {

    private ExtentReports extent =
            ExtentManager.getInstance();

    private ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {


        LogUtils.info("Bắt đầu AUTOTEST");
        System.out.println(
                "Extent Listener: START " + result.getName()
        );

        ExtentTest extentTest =
                extent.createTest(result.getName());

        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");
        LogUtils.info("Đây là testcase thành công" +  result.getName());
    }


    @Override
    public void onTestSkipped(ITestResult result) {
        LogUtils.info("Đây là testcase thất bại" +  result.getName());
        test.get().skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        LogUtils.info("Kết thúc AUTOTEST");
        System.out.println(
                "Extent Listener: FLUSH REPORT"
        );

        extent.flush();

        System.out.println(
                "Extent Report: target/extent-report/index.html"
        );
    }
    @Override
    public void onTestFailure(ITestResult result) {

        LogUtils.error("Đây là testcase thất bại" +  result.getName());
        // Ghi nhận lỗi vào Extent Report
        test.get().fail(result.getThrowable());

        // Kiểm tra WebDriver có tồn tại không
        if (BaseTest.driver != null) {

            String screenshotPath =
                    ScreenshotUtils.capture(
                            BaseTest.driver,
                            result.getName()
                    );

            // Đính kèm Screenshot vào HTML Report
            if (screenshotPath != null) {

                test.get().addScreenCaptureFromPath(
                        screenshotPath
                );
            }
        }
    }
}
