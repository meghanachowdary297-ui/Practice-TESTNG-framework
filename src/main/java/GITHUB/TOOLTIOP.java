package GITHUB;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TOOLTIOP {
	public static void main(String[] args) throws IOException {
		
		WebDriver wb=new ChromeDriver();
		wb.get("https://practice.expandtesting.com/tooltips");
		String exp= "Tooltip on top";
		/*WebElement tool = wb.findElement(By.xpath("//button[@class='btn btn-secondary mb-2']"));
		String actualTooltip = tool.getAttribute("title");
		System.out.print(" "+actualTooltip +tool);
		
		if(exp.equals(actualTooltip))
		{
			System.out.print("tooltipmatched ");
		}*/
		
		Actions act = new Actions(wb);
		WebElement tool = wb.findElement(By.xpath("//button[@class='btn btn-secondary mb-2']"));
		act.moveToElement(tool).perform();
		String toolTipText = tool.getText();
		
		if(exp.equals(toolTipText))
		{
			System.out.print("tooltipmatched ");
		}
		else 
		{
			System.out.print("tooltipnotmatched ");
		}
		
		wb.close();
		
		
	}
}
