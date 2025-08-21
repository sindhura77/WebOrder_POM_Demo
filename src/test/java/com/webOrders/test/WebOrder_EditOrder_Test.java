package com.webOrders.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.webOrders.common.WebOrders_BasePage;
import com.webOrders.common.WebOrders_BaseSetup;
import com.webOrders.home.WebOrders_EditOrderPage;
import com.webOrders.home.WebOrders_HomePage;
import com.webOrders.home.WebOrders_OrdersPage;
import com.webOrders.home.WebOrders_SignInPage;
import com.webOrders.home.WebOrders_ViewAllOrdersPage;
import com.webOrders.utils.WebOrders_TestData;

public class WebOrder_EditOrder_Test extends WebOrders_BaseSetup {
	WebOrders_SignInPage signIn;
	WebOrders_HomePage homePage;
	WebOrders_BasePage basePage;
	WebOrders_OrdersPage orderPage;
	WebOrders_ViewAllOrdersPage viewAllOrderPage;
	WebOrders_EditOrderPage editOrderPage;
	private WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver = getDriver();
		basePage = new WebOrders_BasePage(driver);
	}
	
	@Test(description = "Validate Check All and Uncheck All Button", priority = 1, enabled = true)
	public void verifyCheckAndUncheckAll() throws Exception {
		test = extent.createTest("Test Case 1", "Verify if all orders are checked after clicking Check All button and Unchecked after clicking Uncheck All button");
		signIn = basePage.GoToHomePageAndSignIn("Tester", "test");
		signIn.verifySignInPageText();
		homePage = new WebOrders_HomePage(driver);
		viewAllOrderPage = homePage.clickOnAllOrdersTab();
		viewAllOrderPage.validateTableIsDisplayed();
		viewAllOrderPage.clickCheckAll();
		Assert.assertEquals(true, viewAllOrderPage.verifyAllOrdersSelected(), "All records are not selected");
		viewAllOrderPage.clickUncheckAll();
		Assert.assertEquals(true, viewAllOrderPage.verifyAllOrdersUnselected(), "Records are still selected.");
		basePage.logout();

	}

	
	@Test(description = "create and delete new order", dataProvider = "Delete Order", dataProviderClass = WebOrders_TestData.class, priority = 2, enabled = true)
	public void createAndDeleteOrder(String product, String qty, String custName, String street, String city,
			String state, String zip, String card, String cardNr, String expiry, String expectedResult)
			throws Exception {
		test = extent.createTest("Test Case 2", "Create and Delete Order. Verify if order is deleted successfully");
		signIn = basePage.GoToHomePageAndSignIn("Tester", "test");
		signIn.verifySignInPageText();
		homePage = new WebOrders_HomePage(driver);
		orderPage = homePage.clickOnOrdersTab();
		orderPage.createOrder(product, qty, custName, street, city, state, zip, card, cardNr, expiry, expectedResult);

		if (expectedResult.equalsIgnoreCase("success")) {
			viewAllOrderPage = homePage.clickOnAllOrdersTab();
			viewAllOrderPage.verifyUpdatedOrder(product, qty, custName, street, city, state, zip, card, cardNr, expiry);
			viewAllOrderPage.deleteOrder(custName, product);
			Assert.assertEquals(true, viewAllOrderPage.verifyDeletedRecord(custName), "Record still Exists.");
		}

		basePage.logout();

	}
	
	public void createOrder() {
		
	}

	@Test(description = "create and edit new order", dataProvider = "EditOrdersExcelData", dataProviderClass = WebOrders_TestData.class, priority = 3, enabled = true)
	public void createAndEditOrder(String product, String qty, String custName, String street, String city,
			String state, String zip, String card, String cardNr, String expiry, String expectedResult)
			throws Exception {
		test = extent.createTest("Test Case 3", "Create and Edit Order. Verify if order is edited successfully");
		signIn = basePage.GoToHomePageAndSignIn("Tester", "test");
		signIn.verifySignInPageText();
		homePage = new WebOrders_HomePage(driver);
		orderPage = homePage.clickOnOrdersTab();
		orderPage.createOrder("MyMoney", "5", "Minh", "123 Main St", "Dallas", "IL", "75000", "Visa", "123456789", "12/29", "success"); //change
		viewAllOrderPage = homePage.clickOnAllOrdersTab();
		viewAllOrderPage.clickCheckBox("Minh", "MyMoney"); //change
		editOrderPage = viewAllOrderPage.clickEdit("Minh", "MyMoney"); //change
		editOrderPage.updateFieldSuccess(product, qty, custName, street, city, state, zip, card, cardNr, expiry);
		
		
		if ((expectedResult.equalsIgnoreCase("success"))) {
			viewAllOrderPage.verifyUpdatedOrder(product, qty, custName, street, city, state, zip, card, cardNr, expiry);
			
		} else {
			editOrderPage.validateError(product, qty, custName, street, city, state, zip, card, cardNr, expiry, expectedResult);
		}

		basePage.logout();

	}
}
