package mavenDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MavenExecutionDemo2Test {
@Test
public void mavenExecutionDemoTest() throws InterruptedException {
	Reporter.log("********<<<<<<<<+++++** HI FROM MAVEN CMD LINE 2 **+++++>>>>>>>>********",true);
	WebDriver driver= new EdgeDriver();
	Thread.sleep(3000);
	driver.quit();
}
}
