package com.Acorn;

import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ArrayListmethod  {
	
//addItems(driver,ItemsNeeded)

//}
public static void addItems(WebDriver driver, String[] itemsNeeded)
{
	int j=0;
	java.util.List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
	for (int i = 0; i < products.size(); i++)
	{
		String[] name = products.get(i).getText().split("-");
        String formattedName = name[0].trim();
		java.util.List<String> itemsNeededList = Arrays.asList(itemsNeeded);
		if (itemsNeededList.contains(formattedName))
		{
			j++;
			driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
			if (j == itemsNeeded.length) 
			{
				break;
			}
		}

	}
}
}
