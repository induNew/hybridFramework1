package generic;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class WebDriverCommonLib extends BaseTest{
	
	//select class methods
	public void selectByIndexSSD(WebElement element,int index)
	{
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	
	public void selectBySSD(WebElement element,String value)
	{
		Select sel = new Select(element);
		sel.selectByValue(value);
		
	}
	
	public void selectByVisibleTextSSD(WebElement element,String visbleText)
	{
		Select sel = new Select(element);
		sel.selectByVisibleText(visbleText);
	}
	
	public void getOptionsOfTheDropdown(WebElement element)
	{
		Select sel = new Select(element);
		List<WebElement> options = sel.getOptions();
		for(WebElement ops:options)
		{
			String text = ops.getText();
			System.out.println(text);
		}
	}
	
	//mouse Actions
	
	public void mouseHoverAction(WebElement targetElement)
	{
		Actions act = new Actions(driver);
		act.moveToElement(targetElement).perform();
	}
	
	public void rightClick(WebElement targetElement)
	{
		Actions act = new Actions(driver);
		act.contextClick(targetElement).perform();
	}
	

	//robot class method for copy operation
	
	public void copy() throws AWTException
	{
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_C);
		robot.keyRelease(KeyEvent.VK_C);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	
	public void paste() throws AWTException
	{
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
	}
	
	
	public void takeScreenshotOfTheWebPage(String screenShotFileName) throws IOException
	{
		TakesScreenshot tse=(TakesScreenshot)driver;
		File src = tse.getScreenshotAs(OutputType.FILE);
		File dest = new File("./resource/"+screenShotFileName+".jpeg");
		Files.copy(src, dest);
	}
	
	
	//scroll related method
	
	public void scrollTillPerticularWebElement(WebElement targetelement)
	{
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		Point loc = targetelement.getLocation();
		int xaxis = loc.getX();
		int yaxis = loc.getY();
		jse.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
		
	}
	
	
	
	
	
	
	

}
