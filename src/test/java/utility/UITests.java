package utility;

import org.openqa.selenium.WebElement;

public class UITests {

    public static boolean checkVisibility(WebElement element)
    {
        boolean result = false;
        try {
            result = element.isDisplayed();
        }
        catch (Exception e)
        {

        }
        return result;
    }

    public static boolean checkEnability(WebElement element)
    {
        boolean result = false;
        try {
            result = element.isEnabled();
        }
        catch (Exception e)
        {

        }
        return result;
    }

    public static String checkSpelling(WebElement element)
    {
        String result = "";
        try {
            result = element.getText();
        }
        catch (Exception e)
        {

        }
        return result;
    }

    public static String checkWaterMark(WebElement element)
    {
        String result = "";
        try {
            result = element.getDomAttribute("placeholder");
        }
        catch (Exception e)
        {

        }
        return result;
    }

    public static String checkCSSProperty(WebElement element,String css)
    {
        String result = "";
        try {
            result = element.getCssValue(css);
        }
        catch (Exception e)
        {

        }
        return result;
    }


}
