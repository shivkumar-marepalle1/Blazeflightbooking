package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConfirmationPage extends BasePage {

    @FindBy(xpath = "//h1[normalize-space()='Thank you for your purchase today!']")
    private WebElement confirmationHeading;

    @FindBy(xpath = "//td[normalize-space()='Id']/following-sibling::td")
    private WebElement purchaseId;

    @FindBy(xpath = "//td[normalize-space()='Status']/following-sibling::td")
    private WebElement purchaseStatus;

    @FindBy(xpath = "//td[normalize-space()='Amount']/following-sibling::td")
    private WebElement purchaseAmount;

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isConfirmationDisplayed() {
        return waitUtils.isDisplayed(confirmationHeading);
    }

    public String getPurchaseId() {
        return waitUtils.getText(purchaseId);
    }

    public String getPurchaseStatus() {
        return waitUtils.getText(purchaseStatus);
    }

    public String getPurchaseAmount() {
        return waitUtils.getText(purchaseAmount);
    }
}
