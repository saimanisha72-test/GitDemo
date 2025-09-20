package com.Acorn;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;



public class Streams2 {
	@SuppressWarnings("unlikely-arg-type")
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver=new ChromeDriver(options);
		//Web Table Sorting 
		//step1: Click on column 
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//tr/th[1]")).click();
		//Step 2: capture all the Webelmenets in list
		List<WebElement> values = driver.findElements(By.xpath("//tr/td[1]"));
		//step3: Get text of webelements in New list 
	    List<String> originalList= values.stream().map(s->s.getText()).collect(Collectors.toList());
		//Apply sort on original list 
		List<String> sortedList= originalList.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedList);
		//assert statement
		 Assert.assertTrue(originalList.equals(sortedList));
		 //sorting and pagenation
		 List<String> price;
		 do
		 {
			 List<WebElement> row = driver.findElements(By.xpath("//tr/td[1]"));
		price= row.stream().filter(s->s.getText().contains("Rice")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
		 price.forEach(a->System.out.println(a));
		 if(price.size()<1) {
			 driver.findElement(By.cssSelector("[aria-label='Next']")).click();
			 
		 }	 
		 }while(price.size()<1);
		 
	}

	private static String getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String pricevalue=s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return pricevalue;
	}
}
