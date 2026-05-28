package PRACTICEEVERYDAYSELENIUMSCENARIOS;

import java.time.Duration;
import java.util.Collection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WEBTABLE {
public static void main(String[] args)
{
	WebDriver driver;
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.get("https://demoqa.com/webtables");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	/*driver.findElement(By.xpath("//button[@id='addNewRecordButton']")).click();
	//driver.switchTo().frame("google_ads_top_frame");
	driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Meghana");
	driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Bodapati");
	driver.findElement(By.id("userEmail")).sendKeys("meghana@gmail.com");
	driver.findElement(By.id("age")).sendKeys("26");
	driver.findElement(By.id("salary")).sendKeys("15,00,000");
	driver.findElement(By.id("department")).sendKeys("ECE");
	driver.findElement(By.xpath("//button[@id='submit']")).click();
	//driver.switchTo().defaultContent();
	//driver.close();*/
	int m = driver.findElements(By.xpath("//table[@class='-striped -highlight table table-striped table-bordered table-hover']//tr")).size();
int COLUMNS =driver.findElements(By.xpath("//table[@class='-striped -highlight table table-striped table-bordered table-hover']//th")).size();
	
System.out.print("rows and columns" +m);
System.out.print("	Columns" +COLUMNS);
//driver.close();
	//List<WebElement> rows = driver.findElements(By.tagName("th"));
//	int n= COLUMNS.size();
	//System.out.print(n);
 /*for (int i = 0; i < rows.size(); i++) {

	    if (rows.get(i).getText().equals("Meghana")) {

	        driver.findElements(By.xpath("//span[@title='Delete']")).get(i).click();
	        System.out.print("deleted sucessfully");
	        break;
	    }
	}*/
	//int m = driver.findElements(By.xpath("//table[@class='-striped -highlight table table-striped table-bordered table-hover']//tr")).size();
	for (int i = 2; i <=m; i++) {
		for(int j = 1;j<COLUMNS;j++){
	{
			System.out.print("Started checking");
			String name =driver.findElement(By.xpath("//table[@class='-striped -highlight table table-striped table-bordered table-hover']//tr["+i+"]//td[1]")).getText();
			if(name.equals("Alden"))
			{
				 driver.findElements(By.xpath("//span[@title='Delete']")).get(i-1).click();
			        System.out.print("deleted sucessfully");
			      break;
			}
	}

		//}
	}
		

	 /*   if (rows.get(i).getText().equals("Meghana")) {

	        driver.findElements(By.xpath("//span[@title='Delete']")).get(i).click();
	        System.out.print("deleted sucessfully");
	        break;
	    }*/

	driver.quit();
	

	}}}

