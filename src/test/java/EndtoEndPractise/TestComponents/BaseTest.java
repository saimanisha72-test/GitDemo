package EndtoEndPractise.TestComponents;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Practise1.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
 public LandingPage landingpage;
 public WebDriver initializeDriver()
{
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	return driver;
	
}
 public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//reading json to string 
	String jsonContent=	FileUtils.readFileToString(new File(filePath),
			StandardCharsets.UTF_8);
		
	//string to hash map jackson-- databind 
	ObjectMapper mapper= new ObjectMapper();
	List<HashMap<String, String>> data= mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
	});
	return data;
	}
 
 @Test
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
	       TakesScreenshot ts= (TakesScreenshot)driver;
	     File source=   ts.getScreenshotAs(OutputType.FILE);
	     File file=new File(System.getProperty("user.dir")+"//reports//" + testCaseName + ".png");
	   FileUtils.copyFile(source, file);
	   return System.getProperty("user.dir")+"//reports//"+ testCaseName +".png";
	
}
 
@BeforeMethod
public LandingPage launchapplication()
{
	//WebDriver driver=initializeDriver();
	driver=initializeDriver();
	landingpage= new LandingPage(driver);
	landingpage.goTo();
	return landingpage;
}

}
