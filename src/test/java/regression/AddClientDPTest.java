package regression;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AddClient;
import pages.Login;
import pages.Menu;
import utility.DoLogin;

import java.io.IOException;

import static util.ForDataProvider.getMyData;

public class AddClientDPTest   extends DoLogin {


    @Test(dataProvider = "getData")
    public void addClientTest(
            String clientName,
            String clientSurname,
            String language,
            String streetAddress,
            String streetAddressCont,
            String city,
            String state,
            String zipCode,
            String country,
            String phoneNumber,
            String faxNumber,
            String mobileNumber,
            String emailAddress,
            String webAddress,
            String gender,
            String birthdate,
            String vatId,String tax,
            String expected,String xpathActual
    ) {

        Menu menu = new Menu(driver);
        menu.clickAddClient();

        AddClient addClient = new AddClient(driver);

        addClient.enterClientName(clientName);
        addClient.enterClientSurname(clientSurname);

        addClient.setLanguage(language);

        addClient.enterAddress(streetAddress, streetAddressCont);

        addClient.enterCity(city);
        addClient.enterState(state);
        addClient.enterZipCode(zipCode);

        addClient.enterContactDetails(
                phoneNumber,
                faxNumber,
                mobileNumber,
                emailAddress,
                webAddress
        );

        addClient.setCountry(country);
        addClient.setGender(gender);
      //  addClient.enterBirthDate(birthdate);

        // Excel has only VAT ID column as per your latest sheet
        addClient.enterTaxDetails(vatId,tax);

       addClient.clickSave();


      //  String expected = "Dublicat Entry. Please Verify" ;
        String actual = "";
        try {
            actual = driver.findElement(By.xpath(xpathActual)).getText();

        }
        catch ( Exception c)
        {

        }
        System.out.println("expected="+expected);
        System.out.println("actual="+actual);

        Assert.assertEquals(actual,expected);
    }

    @DataProvider
    Object[][] getData() throws IOException {
        return getMyData("Data/client_data_updated.xlsx","Clients");
    }

}


