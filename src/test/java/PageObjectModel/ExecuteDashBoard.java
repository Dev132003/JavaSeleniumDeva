package PageObjectModel;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.DashBoard;
import com.crm.pom.LoginHRM;

public class ExecuteDashBoard{
	
	@Test
    public void dashboardTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //new Login(driver).login("Admin", "admin123");
        LoginHRM login=new LoginHRM(driver);
		login.username().sendKeys("Admin");
		login.passward().sendKeys("admin123");
		login.Login_button().click();

        DashBoard dashboard = new DashBoard(driver);
        dashboard.clickPIM();

        driver.quit();
    }
}