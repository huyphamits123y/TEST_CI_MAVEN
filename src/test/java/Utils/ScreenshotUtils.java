package Utils;

import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.*;

public class ScreenshotUtils {

    public static String capture(
            WebDriver driver,
            String testName) {

        try {

            if (driver == null) {
                return null;
            }

            File source =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(
                                    OutputType.FILE
                            );

            Path folder =
                    Paths.get("target/screenshots");

            Files.createDirectories(folder);

            Path destination =
                    folder.resolve(testName + ".png");

            Files.copy(
                    source.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return destination.toAbsolutePath().toString();

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}