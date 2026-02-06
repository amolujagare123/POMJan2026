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

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

import static util.ForDataProvider.getMyData;
import static utility.Conversion.getCountry;
import static utility.Conversion.getGender;

public class AddClientDBTest {
    WebDriver driver;
    @BeforeClass
    public void doLogin()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost/ip");

        Login login = new Login(driver);

        login.setUsername("amolujagare@gmail.com");
        login.setPassword("admin123");
        login.clickLogin();
    }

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
            String vatId,String tax

    ) throws ClassNotFoundException, SQLException {


        ArrayList<String> expected = new ArrayList<>();

        expected.add(clientName);
        expected.add(clientSurname);
        expected.add(language.toLowerCase());
        expected.add(streetAddress);
        expected.add(streetAddressCont);
        expected.add(city);
        expected.add(state);
        expected.add(zipCode);
        expected.add(country);
        expected.add(phoneNumber);
        expected.add(faxNumber);
        expected.add(mobileNumber);
        expected.add(emailAddress);
        expected.add(webAddress);
        expected.add(gender);
        expected.add(birthdate);
        expected.add(vatId);
        expected.add(tax);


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

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ip","root","root");
        Statement st = con.createStatement();

        String sql = "select * from ip_clients where client_name='"+clientName+"'";

        ResultSet rs = st.executeQuery(sql);

        ArrayList<String> actual = new ArrayList<>();

        while (rs.next())
        {
            actual.add(rs.getString("client_name"));
            actual.add(rs.getString("client_surname"));
            actual.add(rs.getString("client_language"));
            actual.add(rs.getString("client_address_1"));
            actual.add(rs.getString("client_address_2"));
            actual.add(rs.getString("client_city"));
            actual.add(rs.getString("client_state"));
            actual.add(rs.getString("client_zip"));

            actual.add(getCountry(rs.getString("client_country")));


            actual.add(rs.getString("client_phone"));
            actual.add(rs.getString("client_fax"));
            actual.add(rs.getString("client_mobile"));
            actual.add(rs.getString("client_email"));
            actual.add(rs.getString("client_web"));

            actual.add(getGender(rs.getString("client_gender")));

            actual.add(rs.getString("client_birthdate"));
            actual.add(rs.getString("client_vat_id"));
            actual.add(rs.getString("client_tax_code"));
        }

        System.out.println("actual="+actual);
        System.out.println("expected="+expected);





        // Assert.assertEquals(actual,expected);
    }

    @DataProvider
    Object[][] getData() throws IOException {
        return getMyData("Data/client_data_updated.xlsx","DB Testing");
    }

}


