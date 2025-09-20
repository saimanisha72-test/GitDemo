package com.Acorn;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UiDropdownPractise1 {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println(driver.getTitle());
		driver.findElement(By.id("divpaxinfo")).click();
		// Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		// System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		// int i=1;

		// while(i<5);
		// {
		// driver.findElement(By.id("hrefIncAdt")).click();
		// i++;
		// }

		for (int i = 1; i < 5; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	}
}
