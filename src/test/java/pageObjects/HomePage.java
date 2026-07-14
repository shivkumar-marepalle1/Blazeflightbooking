package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {

    @FindBy(xpath = "//select[@name='fromPort']")
    private WebElement departureCityDropdown;

    @FindBy(xpath = "//select[@name='toPort']")
    private WebElement destinationCityDropdown;

    @FindBy(xpath = "//input[@value='Find Flights']")
    private WebElement findFlightsButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage selectDepartureCity(String city) {
        Select dropdown = new Select(waitUtils.waitForVisibility(departureCityDropdown));
        dropdown.selectByVisibleText(city);
        return this;
    }

    public HomePage selectDestinationCity(String city) {
        Select dropdown = new Select(waitUtils.waitForVisibility(destinationCityDropdown));
        dropdown.selectByVisibleText(city);
        return this;
    }

    public FlightsPage findFlights(String departureCity, String destinationCity) {
        selectDepartureCity(departureCity);
        selectDestinationCity(destinationCity);
        waitUtils.click(findFlightsButton);
        return new FlightsPage(driver);
    }
}
