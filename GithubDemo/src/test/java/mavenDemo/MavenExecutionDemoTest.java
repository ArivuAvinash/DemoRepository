package mavenDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MavenExecutionDemoTest {
@Test
public void mavenExecutionDemoTest() throws InterruptedException {
	Reporter.log("********<<<<<<<<+++++** HI FROM MAVEN CMD LINE 1 **+++++>>>>>>>>********",true);
	WebDriver driver= new ChromeDriver();
	Thread.sleep(3000);
	driver.quit();
}
}
