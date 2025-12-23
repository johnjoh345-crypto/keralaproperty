package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import page.kploginpage;

public class kpbaseclass {
	public static WebDriver driver;
	public static kploginpage ob;
	String url="https://keralaproperty.in/member/login/";
	
	@BeforeClass
	public void open()
	{
		driver=new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void object()
	{
		ob=new kploginpage(driver);
	}

}
