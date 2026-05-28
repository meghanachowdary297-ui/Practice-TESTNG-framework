	package GITHUB;
	
	import java.time.Duration;
import java.util.List;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
	
	public class google {
		
		public static void main(String[] args) throws InterruptedException
		{
		 WebDriver driver;
		 driver= new ChromeDriver();
		 driver.get("https://www.google.com/");
		 driver.manage().window().maximize();
		 
		 WebElement search = driver.findElement(By.xpath("//textarea[@title='Search']"));
		 search.sendKeys("Selenium");
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	        List<WebElement> values = wait.until(
	                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@role='listbox']//li")));
	        System.out.println(values.size());
	        
	
		for(WebElement val:values)
		{
			System.out.println(val.getText());
		}
		
		try
		{
		for(int i=0;i<values.size();i++)
		{
			if(i==2)
			{
			values.get(i).click();
			System.out.println(values.get(i).getText());
			break;
			}
		}
		}
		catch( Exception e)
		{
			e.printStackTrace()
;		}
	driver.close();
	}
	}