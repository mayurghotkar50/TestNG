package selenium.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebOpen {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\Vozon Comsof Pvt Ltd\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("http//www.google.com");
		System.out.println(driver.getTitle());
	}

}
