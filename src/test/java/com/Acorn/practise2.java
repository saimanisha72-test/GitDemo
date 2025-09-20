package com.Acorn;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class practise2 {
	public static void main(String[] args) {
		System.out.println("test");
		WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//*[@id=\"radio-btn-example\"]/fieldset/label[1]/input")).click();
		//driver.findElement(By.id("autocomplete")).sendKeys("Manisha");
		driver.findElement(By.xpath("//*[@id=\"autocomplete\"]")).sendKeys("Manisha");
		driver.findElement(By.xpath("//*[@id=\"dropdown-class-example\"]/option[2]")).click();
		driver.findElement(By.xpath("//*[@id=\"dropdown-class-example\"]/option[3]")).click();
		//method is selected to check whether the checkbox is selected or not
		System.out.println(driver.findElement(By.id("checkBoxOption1")).isSelected());
		driver.findElement(By.id("checkBoxOption1")).click();
		System.out.println(driver.findElement(By.id("checkBoxOption1")).isSelected()); //printing the output in console
		//count the no of checkbox's by using common locators
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		driver.findElement(By.xpath("//*[@id=\"checkBoxOption2\"]")).click();
		//driver.findElement(By.xpath("//*[@id=\"openwindow\"]")).click();
		//driver.findElement(By.id("opentab")).click();
		driver.findElement(By.id("name")).sendKeys("Manisha1234");
		driver.findElement(By.id("alertbtn")).click();
		// driver.findElement(By.xpath("//*[@id=\"confirmbtn\"]")).click();
		System.out.println(driver.switchTo().alert().getText());
		// driver.switchTo().alert().accept();
	      driver.switchTo().alert().dismiss();
	      driver.close();
		
	}

	

}
