package com.Acorn;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practise8 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	System.out.println(driver.findElements(By.tagName("a")).size());
	//limiting webdriver scope
	WebElement footerddriver= driver.findElement(By.id("gf-BIG"));
	System.out.println(footerddriver.findElements(By.tagName("a")).size());
	WebElement columndriver= footerddriver.findElement(By.xpath("//*[@id=\"gf-BIG\"]/table/tbody/tr/td[1]/ul"));
	System.out.println(columndriver.findElements(By.tagName("a")).size());
	for(int i=1;i<columndriver.findElements(By.tagName("a")).size(); i++)
{
		String clickonlinkTab= Keys.chord(Keys.CONTROL,Keys.ENTER);
	columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
}
	Set <String> abc= driver.getWindowHandles();
	Iterator<String> it= abc.iterator();
	while(it.hasNext())
	{
		driver.switchTo().window(it.next());
		System.out.println(driver.getTitle());
	}
	
}
	
}
