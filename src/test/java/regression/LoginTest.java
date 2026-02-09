package regression;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pages.Login;
import utility.OpenUrl;

public class LoginTest extends OpenUrl {

    @Test
    public void loginTest()
    {

        Login login = new Login(driver);

        login.setUsername("amolujagare@gmail.com");
        login.setPassword("admin123");
        login.clickLogin();
    }
}
