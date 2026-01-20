package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.Leave;
import com.crm.pom.LoginHRM;

public class ExecuteClaim {
	 @Test
	    public void leaveTest() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        
	        LoginHRM login=new LoginHRM(driver);
			login.username().sendKeys("Admin");
			login.passward().sendKeys("admin123");
			login.login_button.click();
			
	        Leave leave = new Leave(driver);
	        leave.openLeaveModule();
	        leave.clickApplyLeave();

	        driver.quit();
	    }

}