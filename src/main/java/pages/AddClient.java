package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddClient {

    WebDriver driver;

    public AddClient(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ======================
    // Header Buttons
    // ======================
    @FindBy(xpath = "//button[normalize-space()='Save']")
    WebElement saveButton;

    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    WebElement cancelButton;

    // ======================
    // Personal Information
    // ======================
    @FindBy(id = "client_name")
    WebElement clientName;

    @FindBy(id = "client_surname")
    WebElement clientSurname;

    @FindBy(id = "client_active")
    WebElement activeCheckbox;

    @FindBy(id = "client_language")
    WebElement languageDropdown;

    // ======================
    // Address
    // ======================
    @FindBy(id = "client_address_1")
    WebElement streetAddress1;

    @FindBy(id = "client_address_2")
    WebElement streetAddress2;

    @FindBy(id = "client_city")
    WebElement city;

    @FindBy(id = "client_state")
    WebElement state;

    @FindBy(id = "client_zip")
    WebElement zipCode;

    @FindBy(id = "client_country")
    WebElement countryDropdown;

    // ======================
    // Contact Information
    // ======================
    @FindBy(id = "client_phone")
    WebElement phoneNumber;

    @FindBy(id = "client_fax")
    WebElement faxNumber;

    @FindBy(id = "client_mobile")
    WebElement mobileNumber;

    @FindBy(id = "client_email")
    WebElement emailAddress;

    @FindBy(id = "client_web")
    WebElement webAddress;

    // ======================
    // Additional Personal Info
    // ======================
    @FindBy(id = "client_gender")
    WebElement genderDropdown;

    @FindBy(id = "client_birthdate")
    WebElement birthDate;

    // ======================
    // Taxes Information
    // ======================
    @FindBy(id = "client_vat_id")
    WebElement vatId;

    @FindBy(id = "client_tax_code")
    WebElement taxCode;

    // ======================
    // Methods
    // ======================
    public void enterClientName(String name) {
        clientName.clear();
        clientName.sendKeys(name);
    }

    public void enterClientSurname(String surname) {
        clientSurname.clear();
        clientSurname.sendKeys(surname);
    }

    public void selectLanguage(String language) {
        new Select(languageDropdown).selectByVisibleText(language);
    }

    public void enterAddress(String addr1, String addr2) {
        streetAddress1.sendKeys(addr1);
        streetAddress2.sendKeys(addr2);
    }

    public void enterCity(String cityName) {
        city.sendKeys(cityName);
    }

    public void enterState(String stateName) {
        state.sendKeys(stateName);
    }

    public void enterZipCode(String zip) {
        zipCode.sendKeys(zip);
    }

    public void selectCountry(String country) {
        new Select(countryDropdown).selectByVisibleText(country);
    }

    public void enterContactDetails(String phone, String fax, String mobile, String email, String web) {
        phoneNumber.sendKeys(phone);
        faxNumber.sendKeys(fax);
        mobileNumber.sendKeys(mobile);
        emailAddress.sendKeys(email);
        webAddress.sendKeys(web);
    }

    public void selectGender(String gender) {
        new Select(genderDropdown).selectByVisibleText(gender);
    }

    public void enterBirthDate(String date) {
       // birthDate.sendKeys(date);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].setAttribute('value','"+date+"')",birthDate);

    }

    public void enterTaxDetails(String vat, String tax) {
        vatId.sendKeys(vat);
        taxCode.sendKeys(tax);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }

    @FindBy(id="select2-client_language-container")
    WebElement languageContainer;

    @FindBy(id="select2-client_country-container")
    WebElement countryContainer;

    @FindBy(id="select2-client_gender-container")
    WebElement genderContainer;

    @FindBy (xpath = "//input[@aria-label='Search']")
    WebElement searchBox;

    public void setLanguage(String language)
    {
        languageContainer.click();
        searchBox.sendKeys(language);
        driver.findElement(By.xpath("//li[normalize-space()='"+language+"']")).click();
    }

    public void setCountry(String country)
    {
        countryContainer.click();
        searchBox.sendKeys(country);
        driver.findElement(By.xpath("//li[normalize-space()='"+country+"']")).click();
    }

    public void setGender(String gender)
    {
        genderContainer.click();
        driver.findElement(By.xpath("//li[normalize-space()='"+gender+"']")).click();
    }


}
