package mavenDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MavenExecutionDemo3Test {
@Test
public void mavenExecutionDemoTest() throws InterruptedException {
	Reporter.log("********<<<<<<<<+++++** HI FROM MAVEN CMD LINE 3 **+++++>>>>>>>>********",true);
	WebDriver driver= new FirefoxDriver();
	Thread.sleep(3000);
	driver.quit();
}
}
