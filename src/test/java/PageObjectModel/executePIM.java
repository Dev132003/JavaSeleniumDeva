package PageObjectModel;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.DashBoard;
import com.crm.pom.LoginHRM;
import com.crm.pom.PIM;

public class executePIM {
	    @Test
	    public void pimTest() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        LoginHRM login=new LoginHRM(driver);
			login.username().sendKeys("Admin");
			login.passward().sendKeys("admin123");
			login.login_button.click();
	        new DashBoard(driver).clickPIM();
	       

	        PIM pim = new PIM(driver);
	        pim.clickAddEmployee();

	        driver.quit();
	    }

}