
package tests;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.ITestResult;
import org.testng.Assert;

import base.BaseTest;
import pages.*;
import utils.ExcelUtils;
import utils.WaitUtils;
import utils.ScreenshotUtil;
import utils.TimeUtil;

import java.io.File;
import java.io.IOException;

public class Testing extends BaseTest {

    // Centralized waits, injected into pages
    private WaitUtils wait;

    // Screenshots directory path
    private String screenshotsDir;

    // Global variables to store data captured during the test flow
    private String capturedEmail;
    private String capturedPassword;
    private String generatedCard;

    @BeforeClass
    public void init() {
        // Initialize WaitUtils (driver is already initialized in BaseTest @BeforeSuite)
        wait = new WaitUtils(driver, 10);

        // Prepare Screenshots directory
        screenshotsDir = System.getProperty("user.dir") + File.separator + "Screenshots";
        File dir = new File(screenshotsDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    @AfterMethod
    public void captureScreenshotAfterEachTest(ITestResult result) {
        if (driver == null) {
            System.out.println("Driver is null; skipping screenshot for " + result.getMethod().getMethodName());
            return;
        }
        String testName = result.getMethod().getMethodName();
        String status = (result.getStatus() == ITestResult.SUCCESS) ? "PASS" :
                        (result.getStatus() == ITestResult.FAILURE) ? "FAIL" : "SKIP";
        String timestamp = TimeUtil.getTimestamp();
        String fileName = testName + "_" + status + "_" + timestamp + ".png";
        String filePath = screenshotsDir + File.separator + fileName;

        ScreenshotUtil.captureScreenshot(driver, filePath);
    }
    
    @Test(priority = 1) 
    public void TestCase001_Landing() {
        LandingPage landingPage = new LandingPage(driver, wait);
        
        landingPage.clickEnter();
    }

    @Test(priority = 2, dependsOnMethods = "TestCase001_Landing")
    public void TestCase002_Main() {
        MainPage mainPage = new MainPage(driver, wait);
        mainPage.clickSignUp();
    }

    @Test(priority = 3, dependsOnMethods = "TestCase002_Main")
    public void TestCase003_ZipCode() throws IOException {
        // Read zip from the cleaned Excel file
        String zip = ExcelUtils.getZipFromSheet();  // expects src/test/resources/testdata.xlsx, Sheet1, A2
        System.out.println("[ZipCode] ZIP from Excel: " + zip);
        Assert.assertNotNull(zip, "ZIP read from Excel is null");
        Assert.assertFalse(zip.trim().isEmpty(), "ZIP read from Excel is empty");

        ZipCodePage zipCodePage = new ZipCodePage(driver, wait);
        zipCodePage.enterZipcode(zip); // page sanitizes non-digits → keeps 5/6 digits
        zipCodePage.clickContinue();
    }

    @Test(priority = 4, dependsOnMethods = "TestCase003_ZipCode")
    public void TestCase004_Signup() throws IOException {
        // Read from Sheet1 (your file’s actual sheet name)
    	Object[][] data = ExcelUtils.getTestData("Sheet1"); // not "Users"
        // Column mapping in Sheet1:
        // 0: ZipCode | 1: FirstName | 2: LastName | 3: Email | 4: Password
        String fName = String.valueOf(data[0][1]);
        String lName = String.valueOf(data[0][2]);
        String pass  = String.valueOf(data[0][4]);

        System.out.printf("[Signup] FirstName=%s, LastName=%s, Password=%s%n", fName, lName, pass);

        SignupForm signupForm = new SignupForm(driver, wait);
        signupForm.enterFirstName(fName);
        signupForm.enterLastName(lName);
        // Use a unique email per run (even though a static email exists in Excel)
        signupForm.enterEmail(fName.toLowerCase().replaceAll("\\s+","") + System.currentTimeMillis() + "@test.com");
        signupForm.enterPassword1(pass);
        signupForm.enterPassword2(pass);
        signupForm.clickRegisterBtn();
    }

    @Test(priority = 5, dependsOnMethods = "TestCase004_Signup")
    public void TestCase005_AccountCreated() throws IOException {
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver, wait);

        capturedEmail = accountCreatedPage.getTempEmail();
        capturedPassword = accountCreatedPage.getTempPassword();

        System.out.printf("[AccountCreated] Email=%s, Password=%s%n", capturedEmail, capturedPassword);
        Assert.assertNotNull(capturedEmail, "Temp email is null");
        Assert.assertNotNull(capturedPassword, "Temp password is null");

        // Write the newly created credentials to a generated file (ExcelUtils should close streams properly)
        ExcelUtils.writeCredentials(capturedEmail, capturedPassword);

        accountCreatedPage.clickHere();
    }

    @Test(priority = 6, dependsOnMethods = "TestCase005_AccountCreated")
    public void TestCase006_Login() throws IOException {
        String[] creds = ExcelUtils.readGeneratedCredentials();
        Assert.assertNotNull(creds, "Generated credentials are null");
        Assert.assertTrue(creds.length >= 2, "Generated credentials array length is insufficient");

        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.enterEmail(creds[0]);
        loginPage.enterPassword(creds[1]);
        loginPage.clickLogin();
    }

    @Test(priority = 7, dependsOnMethods = "TestCase006_Login")
    public void TestCase007_Search() {
        SearchPage searchPage = new SearchPage(driver, wait);
        searchPage.enterBookName("White Fang");
        searchPage.clickSearchBtn();
    }

    @Test(priority = 8, dependsOnMethods = "TestCase007_Search")
    public void TestCase008_AddToCart() {
        AddtoCartPage addtoCartPage = new AddtoCartPage(driver, wait);
        addtoCartPage.clickAddToCartBtn();
        addtoCartPage.clickOnCart();
    }

    @Test(priority = 9, dependsOnMethods = "TestCase008_AddToCart")
    public void TestCase009_Cart() {
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.clickOnCheckoutBtn();
        cartPage.clickOnTestPortalLink();
    }

    @Test(priority = 10, dependsOnMethods = "TestCase009_Cart")
    public void TestCase010_CreditCard() {
        CreditcardGeneratorPage creditcardGeneratorPage = new CreditcardGeneratorPage(driver, wait);
        creditcardGeneratorPage.clickOnGeneratorLink();
        creditcardGeneratorPage.clickOnGenerateBtn();

        generatedCard = creditcardGeneratorPage.getCardDetails();
        System.out.println("[CreditCard] Generated card: " + generatedCard);
        Assert.assertNotNull(generatedCard, "Generated card is null");
        Assert.assertFalse(generatedCard.trim().isEmpty(), "Generated card is empty");

        creditcardGeneratorPage.goBackToPayment();
    }

    @Test(priority = 11, dependsOnMethods = "TestCase010_CreditCard")
    public void TestCase011_Payment() {
        PaymentPage paymentPage = new PaymentPage(driver, wait);
        paymentPage.enterCardNumber(generatedCard);
        paymentPage.clickMakePaymentBtn();

        String orderId = paymentPage.getOrderId();
        System.out.println("Test Complete! Order ID generated: " + orderId);
        Assert.assertNotNull(orderId, "Order ID is null");
        Assert.assertFalse(orderId.trim().isEmpty(), "Order ID is empty");
    }
}
