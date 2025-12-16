package com.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String scenarioName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Folder path
        String folderPath = "test-output\\screenshots";
        File screenshotDir = new File(folderPath);
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }

        // ✅ Add file separator
        String dest = folderPath + File.separator + scenarioName.replaceAll(" ", "_") + "_" + timestamp + ".png";

        try {
            FileUtils.copyFile(src, new File(dest));
            System.out.println("📸 Screenshot saved: " + dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
