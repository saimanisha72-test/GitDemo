package TestNGTutorial;

import org.testng.annotations.Test;

public class TestPractise2 {
@Test
public void Weeks() {
	System.out.println("Monday");
}
@Test(groups= {"Smoke"})

public void year(){
	System.out.println("Feb");
}
	
}

