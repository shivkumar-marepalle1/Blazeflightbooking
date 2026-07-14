package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage extends BasePage {

    @FindBy(xpath = "//h2[contains(normalize-space(),'has been reserved')]")
    private WebElement purchaseHeading;

    @FindBy(id = "inputName")
    private WebElement passengerNameTextBox;

    @FindBy(id = "address")
    private WebElement addressTextBox;

    @FindBy(id = "city")
    private WebElement cityTextBox;

    @FindBy(id = "state")
    private WebElement stateTextBox;

    @FindBy(id = "zipCode")
    private WebElement zipCodeTextBox;

    @FindBy(id = "cardType")
    private WebElement cardTypeDropdown;

    @FindBy(id = "creditCardNumber")
    private WebElement creditCardNumberTextBox;

    @FindBy(id = "creditCardMonth")
    private WebElement creditCardMonthTextBox;

    @FindBy(id = "creditCardYear")
    private WebElement creditCardYearTextBox;

    @FindBy(id = "nameOnCard")
    private WebElement nameOnCardTextBox;

    @FindBy(id = "rememberMe")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//input[@value='Purchase Flight']")
    private WebElement purchaseFlightButton;

    public PurchasePage(WebDriver driver) {
        super(driver);
    }

    public boolean isPurchasePageDisplayed() {
        return waitUtils.isDisplayed(purchaseHeading);
    }

    public PurchasePage enterPassengerDetails(String name, String address,
            String city, String state, String zipCode) {
        waitUtils.type(passengerNameTextBox, name);
        waitUtils.type(addressTextBox, address);
        waitUtils.type(cityTextBox, city);
        waitUtils.type(stateTextBox, state);
        waitUtils.type(zipCodeTextBox, zipCode);
        return this;
    }

    public PurchasePage enterPaymentDetails(String cardType, String cardNumber,
            String month, String year, String nameOnCard) {
        Select dropdown = new Select(waitUtils.waitForVisibility(cardTypeDropdown));
        dropdown.selectByVisibleText(cardType);
        waitUtils.type(creditCardNumberTextBox, cardNumber);
        waitUtils.type(creditCardMonthTextBox, month);
        waitUtils.type(creditCardYearTextBox, year);
        waitUtils.type(nameOnCardTextBox, nameOnCard);
        return this;
    }

    public PurchasePage selectRememberMe() {
        if (!rememberMeCheckbox.isSelected()) {
            waitUtils.click(rememberMeCheckbox);
        }
        return this;
    }

    public ConfirmationPage clickPurchaseFlight() {
        waitUtils.click(purchaseFlightButton);
        return new ConfirmationPage(driver);
    }
}
