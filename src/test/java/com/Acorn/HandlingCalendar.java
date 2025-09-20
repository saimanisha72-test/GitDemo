package com.Acorn;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandlingCalendar {
public static void main(String[] args) throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	//WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(15));
	driver.get("https://www.path2usa.com/travel-companions");
	Thread.sleep(5000);
	driver.findElement(By.id("form-field-travel_from")).sendKeys("Test");
	//w.until(ExpectedConditions.
			//elementToBeClickable(By.xpath("//input[@name='form_fields[travel_comp_date]']/parent::div")));
	driver.findElement(By.xpath("//input[@name='form_fields[travel_comp_date]']/parent::div/input")).click();
	//April 23

	//while(!driver.findElement(By.cssSelector("[class='datepicker-days'] [class='datepicker-switch']")).getText().contains("May"))
	//{
	//driver.findElement(By.cssSelector("[class='datepicker-days'] th[class='next']")).click();
	//}
	
	List<WebElement> dates= driver.findElements(By.className("flatpickr-day"));
	//Grab common attribute//Put into list and iterate
	int count=driver.findElements(By.className("flatpickr-day")).size();

	for(int i=0;i<count;i++)
	{
	String text=driver.findElements(By.className("flatpickr-day")).get(i).getText();
	if(text.equalsIgnoreCase("21"))
	{
	driver.findElements(By.className("flatpickr-day")).get(i).click();
	break;
	}
}
}
}
