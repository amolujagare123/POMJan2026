package UITesting;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.Login;
import utility.OpenUrl;

import static utility.UITests.*;

public class LoginTest extends OpenUrl {

    Login login;

    @BeforeClass
    public void initLogin()
    {
       login = new Login(driver);
    }

   /* @Test
    public void txtUsernameCheckVisibility()
    {
        boolean expected = true ;
        boolean actual = false;
        try {
             actual = login.txtUsername.isDisplayed();
        }
        catch (Exception e)
        {

        }
        Assert.assertEquals(actual,expected);
    }*/

    @Test
    public void txtUsernameCheckVisibility()
    {
        boolean expected = true ;
        boolean actual = checkVisibility(login.txtUsername);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void txtPasswordCheckVisibility()
    {
        boolean expected = true ;
        boolean actual = checkVisibility(login.lblPassword);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void txtUsernameCheckEnability()
    {
        boolean expected = true ;
        boolean actual = checkEnability(login.txtUsername);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void txtPasswordCheckEnability()
    {
        boolean expected = true ;
        boolean actual = checkEnability(login.txtPassword);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void lblPasswordCheckSpelling()
    {
        String expected = "Password" ;
        String actual = checkSpelling(login.lblPassword);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void lblEmailCheckWatermark()
    {
        String expected = "Email" ;
        String actual = checkWaterMark(login.txtUsername);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void lblPasswordCheckWatermark()
    {
        String expected = "Email" ;
        String actual = checkWaterMark(login.txtPassword);
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void lblPasswordCheckFontSize()
    {
        String expected = "14px" ;
        String actual = checkCSSProperty(login.lblPassword,"font-size");
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void lblPasswordCheckFontFamily()
    {
        String expected = "-apple-system, system-ui, BlinkMacSystemFont, \"Segoe UI\", Roboto, \"Helvetica Neue\", Arial, sans-serif" ;
        String actual = checkCSSProperty(login.lblPassword,"font-family");
        Assert.assertEquals(actual,expected);
    }

    @Test
    public void btnLoginCheckColor()
    {
        String expected = "#2C8EDD" ;
        String color = checkCSSProperty(login.btnLogin,"background-color");

        String actual = Color.fromString(color).asHex().toUpperCase();

        System.out.println("actual="+actual);
        System.out.println("expected="+expected);

        Assert.assertEquals(actual,expected);
    }
}
