package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FlightsPage extends BasePage {

    @FindBy(xpath = "//h3[contains(normalize-space(),'Flights from')]")
    private WebElement flightsHeading;

   // @FindBy(css = "table.table tbody tr")
    @FindBy(xpath = "//table[@class=\"table\"]//tbody//tr")
    private List<WebElement> flightRows;

    public FlightsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFlightsPageDisplayed() {
        return waitUtils.isDisplayed(flightsHeading);
    }

    public int getFlightCount() {
        return flightRows.size();
    }

    public double getLowestFlightPrice() {
        return findLowestPriceRow().price;
    }

    public PurchasePage chooseLowestPriceFlight() {
        LowestPriceResult result = findLowestPriceRow();
        WebElement chooseButton = result.row.findElement(
            By.xpath(".//input[@value='Choose This Flight']")
        );
        waitUtils.click(chooseButton);
        return new PurchasePage(driver);
    }

    private LowestPriceResult findLowestPriceRow() {
        if (flightRows.isEmpty()) {
            throw new IllegalStateException("No flight rows were found");
        }

        double lowestPrice = Double.MAX_VALUE;
        WebElement lowestPriceRow = null;

        for (WebElement row : flightRows) {
            String priceText = row.findElement(By.xpath("./td[6]")).getText();
            double price = Double.parseDouble(priceText.replace("$", "").trim());

            if (price < lowestPrice) {
                lowestPrice = price;
                lowestPriceRow = row;
            }
        }

        return new LowestPriceResult(lowestPrice, lowestPriceRow);
    }

    private static class LowestPriceResult {
        private final double price;
        private final WebElement row;

        private LowestPriceResult(double price, WebElement row) {
            this.price = price;
            this.row = row;
        }
    }
}
