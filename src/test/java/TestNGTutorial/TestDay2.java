package TestNGTutorial;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestDay2 {
@Test
public void day2() {
	System.out.println("Day2");
}

@BeforeTest
public void demo2() {
	System.out.println("Day212");
}
@BeforeClass
public void test3() {
	System.out.println("Before executing any methods in the class");
}
@Test
public void demo4() {
	System.out.println("Day21234");
}
@AfterClass
public void demo9() {
	System.out.println("After executing any methods in the class");
}
@Test(groups= {"Smoke"})
public void Annual() {
	System.out.println("Tag name is smaoke ");
}
}
