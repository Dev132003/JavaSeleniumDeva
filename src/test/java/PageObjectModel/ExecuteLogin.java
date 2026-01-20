package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.LoginHRM;

public class ExecuteLogin {
	@Test
	public void Login() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		LoginHRM log = new LoginHRM(driver);
		log.username().sendKeys("Admin");
		log.passward().sendKeys("admin123");
		log.Login_button().click();
		Thread.sleep(5000);
		driver.quit();
		
	}

}
