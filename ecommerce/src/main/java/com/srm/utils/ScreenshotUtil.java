package com.srm.utils;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

	public static String takeScreenshot(WebDriver driver, String fileName) {

	    try {
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);

	        String path = "screenshots/" + fileName + "_" + System.currentTimeMillis() + ".png";

	        File dest = new File(path);
	        FileHandler.copy(src, dest);

	        return path;

	    } catch (Exception e) {
	        return null;
	    }
	}
}