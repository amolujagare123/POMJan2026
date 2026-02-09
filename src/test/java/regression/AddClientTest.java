package regression;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.AddClient;
import pages.Login;
import pages.Menu;
import utility.DoLogin;

public class AddClientTest  extends DoLogin {


    @Test
    public void AddClientTest()
    {
        Menu menu = new Menu(driver);
        menu.clickAddClient();
        AddClient addClient = new AddClient(driver);
        addClient.enterClientName("Amol");
        addClient.enterClientSurname("Ujagare");

        addClient.setLanguage("Spanish");
        addClient.setCountry("Malaysia");
        addClient.setGender("Female");
        addClient.enterBirthDate("23/01/2098");


        addClient.enterAddress(
                "Shivaji Nagar",
                "Near Bus Stand"
        );

        addClient.enterCity("Pune");
        addClient.enterState("Maharashtra");
        addClient.enterZipCode("411005");

        addClient.enterContactDetails(
                "0201234567",
                "0207654321",
                "9876543210",
                "amol.ujagare@testmail.com",
                "https://amolujagare.net"
        );

        addClient.enterTaxDetails(
                "VAT12345",
                "TAX67890"
        );


        addClient.clickSave();



    }
}


