
package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Paths;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            try {
                Files.createDirectories(
                        Paths.get("target/extent-report")
                );
            } catch (Exception e) {
                throw new RuntimeException(
                        "Cannot create report directory", e
                );
            }

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            "target/extent-report/index.html"
                    );

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Project", "SauceDemo");
            extent.setSystemInfo("Framework", "Selenium + TestNG");
            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }
}
