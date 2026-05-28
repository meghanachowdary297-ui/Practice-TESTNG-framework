package GITHUB;

import org.openqa.selenium.chrome.ChromeDriver;


import org.apache.commons.io.FileUtils;


import java.io.File;
import java.io.IOException;

import org.apache.commons.lang3.reflect.FieldUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class takescreenshot {
	//private static final String FileUtils = null;

	public static void main(String[] args) throws IOException {
		
	WebDriver wb=new ChromeDriver();
	wb.get("https://github.com/signup");
	TakesScreenshot ts= (TakesScreenshot)wb ;
	File myfile = ts.getScreenshotAs(OutputType.FILE);
	File outputFile = new File("screenshot.png");
	FileUtils.copyFile(myfile, outputFile);
	
	
	
	
	}
        
}
