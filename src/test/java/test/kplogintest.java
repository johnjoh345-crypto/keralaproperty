package test;


import org.testng.annotations.Test;

import base.kpbaseclass;

public class kplogintest {
	public class kptest extends kpbaseclass{
		@Test
		public void logintest()
		{
			ob.login("johnjohn345@gmail.com","john@1234");
			ob.butclick();
		}
	
		 @Test
		    public void displayTitle() {
		        String title = driver.getTitle();
		        System.out.println("Page Title is: " + title);
		    }
	}

}
