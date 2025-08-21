package com.webOrders.test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.webOrders.common.WebOrders_BasePage;
import com.webOrders.common.WebOrders_BaseSetup;
import com.webOrders.home.WebOrders_HomePage;
import com.webOrders.home.WebOrders_OrdersPage;
import com.webOrders.home.WebOrders_SignInPage;
import com.webOrders.home.WebOrders_ViewAllOrdersPage;

public class WebOrder_UpdateOrder_Test extends WebOrders_BaseSetup {
	
	WebOrders_SignInPage signIn;
	WebOrders_HomePage homePage;
	WebOrders_BasePage basePage;
	WebOrders_OrdersPage orderPage;
	WebOrders_ViewAllOrdersPage allOrderPage;
	private WebDriver driver;


	@BeforeClass
	public void setUp() {
		driver = getDriver();
		basePage = new WebOrders_BasePage(driver);
	}
	
	
	
	
	
}
