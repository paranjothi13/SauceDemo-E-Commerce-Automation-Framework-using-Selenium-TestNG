package genericUtily;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class screenShotUtility {

    public static void takeScreenshot(WebDriver driver, String testName) {

        if (driver == null) {
            System.out.println("Driver is NULL → Screenshot not captured");
            return;
        }

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            File folder = new File("./screenshots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            File dest = new File(
                "./screenshots/" + testName + "_" + System.currentTimeMillis() + ".png"
            );

            FileUtils.copyFile(src, dest);
            System.out.println("Screenshot saved: " + dest.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
