package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.ConfirmationPage;
import pageObjects.FlightsPage;
import pageObjects.PurchasePage;

public class BlazeDemoTest extends BaseTest {

    @Test
    public void purchaseLowestPriceFlight() {
        FlightsPage flightsPage = homePage.findFlights("Paris", "Rome");
        Assert.assertTrue(flightsPage.isFlightsPageDisplayed(), "Flights page was not displayed");
        Assert.assertTrue(flightsPage.getFlightCount() > 0, "No flights were displayed");

        double lowestPrice = flightsPage.getLowestFlightPrice();
        System.out.println("Lowest flight price: $" + lowestPrice);

        PurchasePage purchasePage = flightsPage.chooseLowestPriceFlight();
        Assert.assertTrue(purchasePage.isPurchasePageDisplayed(), "Purchase page was not displayed");

        purchasePage.enterPassengerDetails(
            "Shivkumar", "5 Avenue Anatole France", "Paris", "France", "75007"
        );
        purchasePage.enterPaymentDetails(
            "American Express", "154466665", "12", "2027", "Shiv Swami"
        );
        purchasePage.selectRememberMe();

        ConfirmationPage confirmationPage = purchasePage.clickPurchaseFlight();
        Assert.assertTrue(
            confirmationPage.isConfirmationDisplayed(),
            "Purchase confirmation was not displayed"
        );
        Assert.assertFalse(confirmationPage.getPurchaseId().isEmpty(), "Purchase ID was empty");

        System.out.println("Purchase ID: " + confirmationPage.getPurchaseId());
        System.out.println("Status: " + confirmationPage.getPurchaseStatus());
        System.out.println("Amount: " + confirmationPage.getPurchaseAmount());
    }
}
