package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Menu {

    WebDriver driver;

    public Menu(WebDriver driver) {

        PageFactory.initElements(driver, this);
    }

    // Dashboard
    @FindBy(xpath = "//a[normalize-space()='Dashboard']")
    WebElement dashboard;

    // Clients
    @FindBy(xpath = "//span[normalize-space()='Clients']/ancestor::a")
    WebElement clientsMenu;

    @FindBy(xpath = "//a[normalize-space()='Add Client']")
    WebElement addClient;

    @FindBy(xpath = "//a[normalize-space()='View Clients']")
    WebElement viewClients;

    // Quotes
    @FindBy(xpath = "//span[normalize-space()='Quotes']/ancestor::a")
    WebElement quotesMenu;

    @FindBy(xpath = "//a[normalize-space()='Create Quote']")
    WebElement createQuote;

    @FindBy(xpath = "//a[normalize-space()='View Quotes']")
    WebElement viewQuotes;

    // Invoices
    @FindBy(xpath = "//span[normalize-space()='Invoices']/ancestor::a")
    WebElement invoicesMenu;

    @FindBy(xpath = "//a[normalize-space()='Create Invoice']")
    WebElement createInvoice;

    @FindBy(xpath = "//a[normalize-space()='View Invoices']")
    WebElement viewInvoices;

    @FindBy(xpath = "//a[normalize-space()='View Recurring Invoices']")
    WebElement viewRecurringInvoices;

    // Payments
    @FindBy(xpath = "//span[normalize-space()='Payments']/ancestor::a")
    WebElement paymentsMenu;

    @FindBy(xpath = "//a[normalize-space()='Enter Payment']")
    WebElement enterPayment;

    @FindBy(xpath = "//a[normalize-space()='View Payments']")
    WebElement viewPayments;

    @FindBy(xpath = "//a[normalize-space()='View Online Payment Logs']")
    WebElement onlinePaymentLogs;

    // Products
    @FindBy(xpath = "//span[normalize-space()='Products']/ancestor::a")
    WebElement productsMenu;

    @FindBy(xpath = "//a[normalize-space()='Create product']")
    WebElement createProduct;

    @FindBy(xpath = "//a[normalize-space()='View Products']")
    WebElement viewProducts;

    @FindBy(xpath = "//a[normalize-space()='View Product Families']")
    WebElement viewProductFamilies;

    @FindBy(xpath = "//a[normalize-space()='View Product Units']")
    WebElement viewProductUnits;

    // Tasks
    @FindBy(xpath = "//span[normalize-space()='Tasks']/ancestor::a")
    WebElement tasksMenu;

    @FindBy(xpath = "//a[normalize-space()='Create Task']")
    WebElement createTask;

    @FindBy(xpath = "//a[normalize-space()='View Tasks']")
    WebElement viewTasks;

    @FindBy(xpath = "//a[normalize-space()='Create Project']")
    WebElement createProject;

    @FindBy(xpath = "//a[normalize-space()='View Projects']")
    WebElement viewProjects;

    // Reports
    @FindBy(xpath = "//span[normalize-space()='Reports']/ancestor::a")
    WebElement reportsMenu;

    @FindBy(xpath = "//a[normalize-space()='Invoice Aging']")
    WebElement invoiceAging;

    @FindBy(xpath = "//a[normalize-space()='Payment History']")
    WebElement paymentHistory;

    @FindBy(xpath = "//a[normalize-space()='Sales by Client']")
    WebElement salesByClient;

    @FindBy(xpath = "//a[normalize-space()='Sales by Date']")
    WebElement salesByDate;

    // Methods
    public void clickDashboard() { dashboard.click(); }

   /* public void openClientsMenu()
    { clientsMenu.click(); }*/
    public void clickAddClient()
    {
        clientsMenu.click();
        addClient.click();
    }


    public void clickViewClients()
    {   clientsMenu.click();
        viewClients.click();
    }

    public void openQuotesMenu() { quotesMenu.click(); }
    public void clickCreateQuote() { createQuote.click(); }
    public void clickViewQuotes() { viewQuotes.click(); }

    public void openInvoicesMenu() { invoicesMenu.click(); }
    public void clickCreateInvoice() { createInvoice.click(); }
    public void clickViewInvoices() { viewInvoices.click(); }
    public void clickViewRecurringInvoices() { viewRecurringInvoices.click(); }

    public void openPaymentsMenu() { paymentsMenu.click(); }
    public void clickEnterPayment() { enterPayment.click(); }
    public void clickViewPayments() { viewPayments.click(); }
    public void clickOnlinePaymentLogs() { onlinePaymentLogs.click(); }

    public void openProductsMenu() { productsMenu.click(); }
    public void clickCreateProduct() { createProduct.click(); }
    public void clickViewProducts() { viewProducts.click(); }
    public void clickViewProductFamilies() { viewProductFamilies.click(); }
    public void clickViewProductUnits() { viewProductUnits.click(); }

    public void openTasksMenu() { tasksMenu.click(); }
    public void clickCreateTask() { createTask.click(); }
    public void clickViewTasks() { viewTasks.click(); }
    public void clickCreateProject() { createProject.click(); }
    public void clickViewProjects() { viewProjects.click(); }

    public void openReportsMenu() { reportsMenu.click(); }
    public void clickInvoiceAging() { invoiceAging.click(); }
    public void clickPaymentHistory() { paymentHistory.click(); }
    public void clickSalesByClient() { salesByClient.click(); }
    public void clickSalesByDate() { salesByDate.click(); }
}
