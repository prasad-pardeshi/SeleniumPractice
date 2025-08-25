package testComponent;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import naukri.pageobjects.CartPage;
import naukri.pageobjects.CheckoutPage;
import naukri.pageobjects.ConfirmationPage;
import naukri.pageobjects.LandingPage;
import naukri.pageobjects.ProductCatalog;

public class SubmitOrder extends BaseTest{

	@Test
	public void submitOrder() throws IOException, InterruptedException
	{
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		
		
		ProductCatalog productCatalog=	landingPage.loginPage("imprasad@gmail.com", "Prasad@123");
		
		//ProductCatalog productCatalog = new ProductCatalog(driver);
		List<WebElement> products =productCatalog.getProductList();		
		
		//add product to cart
		productCatalog.addProductToCart(productName);
		CartPage cartPage = productCatalog.goToCartPage();
		
		Boolean match = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartPage.GoToCheckOut();
		
		checkoutpage.selectCountry("india");
		ConfirmationPage conformationpage = checkoutpage.submitOrder();
		String confirmMessage = conformationpage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		System.out.println("Test Passed");
		
		
	}

}
