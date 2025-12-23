package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class kploginpage {
	WebDriver driver;
	@FindBy(name="ulogin")
	WebElement kpname;
	@FindBy(name="upass")
	WebElement kppass;
	@FindBy(id="sub_logbtn")
	WebElement kplogbut;
	
	public kploginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void login(String un,String pswd)
	{
		kpname.sendKeys(un);
		kppass.sendKeys(pswd);
	}
	public void butclick()
	{
		kplogbut.click();
	}

}
