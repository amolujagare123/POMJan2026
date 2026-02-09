package regression;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pages.ForgotPassword;
import pages.Login;
import utility.OpenUrl;

public class ForgotPasswordTest extends OpenUrl {

    @Test
    public void loginTest()
    {


        Login login = new Login(driver);
        login.clickForgotPassword();


        ForgotPassword forgotPassword = new ForgotPassword(driver);
        forgotPassword.setEmail("amol@gmail.com");
        forgotPassword.clickReset();

    }
}
