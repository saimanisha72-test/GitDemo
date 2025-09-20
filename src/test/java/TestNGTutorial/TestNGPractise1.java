package TestNGTutorial;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGPractise1 {
    @AfterTest
	public void demo() {
		System.out.println("Hello");
	}
    @Test
    public void day1() {
    	System.out.println("HI one");
    }
    @Test
    public void day3() {
    	System.out.println("Test day3");
    }
    @BeforeMethod
    public void Test5() {
    	System.out.println("I Will print before every test method in this class");
    }
    @Test
    public void day9() {
    	System.out.println("Test day89");
    }
    @AfterMethod
    public void Test8() {
    	System.out.println("I Will execute after every test method in this class");
    }
}
