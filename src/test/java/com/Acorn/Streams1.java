package com.Acorn;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.sun.tools.javac.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Streams1 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver=new ChromeDriver(options);
	//Count the number of names starting with Alphabet A
	ArrayList<String> names= new ArrayList<String>();
	names.add("Abhijith");
	names.add("Rama");
	names.add("Alekya");
	names.add("Adam");
	int c=0;
	for(int i=0;i<names.size();i++)
	{
		String actual= names.get(i);
				if (actual.startsWith("A"))
				{
					c++;
				}
	}
	System.out.println(c);
	
				}
	
public void StremPrac()	
{
	ArrayList<String> names= new ArrayList<String>();
	names.add("Abhijith");
	names.add("Rama");
	names.add("Alekya");
	names.add("Adam");
	//Print all the names of arraylist where name is lenth of four 
	names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
	//if only one name then use limit 1
	names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
}

public void Stream3()
{
	Stream.of("Rama","Abhijeth","Alekya","don")
	.filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
}
public void Stream4()
{
	//Print name which has firts letter as A with Uppercase and sorted
	//Using arrays , covert to arraylist
	List<String> names= (List<String>) Arrays.asList("Abhijeth","Rama","Adam","Alekya","Man");
	//names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase().forEach(s->System.out.println(s)));
}
}


