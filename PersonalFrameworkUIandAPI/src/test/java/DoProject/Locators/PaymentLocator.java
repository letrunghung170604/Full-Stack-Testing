package DoProject.Locators;

import DoPrepare.Keywords.UiKeywords;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentLocator {

    protected WebDriver driver;
    protected UiKeywords uiKeywords;
    protected String loginUrl = "https://automationexercise.com/login";
    protected String dashboardUrl = "https://automationexercise.com/";
    protected String paymentUrl = "https://automationexercise.com/payment";
    protected String cartUrl = "https://automationexercise.com/view_cart";
    protected String checkoutUrl = "https://automationexercise.com/checkout";
    protected String orderPlacedUrl = "https://automationexercise.com/payment_done";

    @FindBy(xpath = "//h2[normalize-space()='Login to your account']") protected WebElement loginTitle;
    @FindBy(xpath = "//input[@data-qa='login-email']") protected WebElement emailField;
    @FindBy(xpath = "//input[@placeholder='Password']") protected WebElement passwordField;
    @FindBy(xpath = "//button[normalize-space()='Login']") protected WebElement loginButton;
    @FindBy(xpath = "//a[normalize-space()='Logout']") protected WebElement logoutButton;
    @FindBy(xpath = "//a[normalize-space()='Delete Account']") protected WebElement deleteButton;
    @FindBy(xpath = "//li[10]//a[1]") protected WebElement loggedInButton;

    @FindBy(xpath = "//h2[normalize-space()='Features Items']") protected WebElement featuredItems;
    @FindBy(css = "#cartModal a[href='/view_cart']") protected WebElement viewCart;
    @FindBy(xpath = "(//div[@class='features_items']//div[@class='product-image-wrapper'])[1]") protected WebElement firstFeaturedProductCard;

    @FindBy(xpath = "((//div[@class='features_items']//div[@class='product-image-wrapper'])[1]//a[contains(@class,'add-to-cart')])[1]") protected WebElement addToCartButton;
    @FindBy(id = "cartModal") protected WebElement cartModal;
    @FindBy(xpath = "//a[normalize-space()='Proceed To Checkout']") protected WebElement proceedToCheckoutButton;
    @FindBy(xpath = "//a[normalize-space()='Place Order']") protected WebElement placeOrderButton;

    @FindBy(xpath = "//h2[normalize-space()='Payment']") protected WebElement paymentTitle;
    @FindBy(xpath = "//input[@name='name_on_card']") protected WebElement nameOnCardField;
    @FindBy(xpath = "//input[@name='card_number']") protected WebElement cardNumberField;
    @FindBy(xpath = "//input[@name='cvc']") protected WebElement cvcField;
    @FindBy(xpath = "//input[@name='expiry_month']") protected WebElement expiryMonthField;
    @FindBy(xpath = "//input[@name='expiry_year']") protected WebElement expiryYearField;
    @FindBy(xpath = "//button[@id='submit']") protected WebElement payAndConfirmOrderButton;

    @FindBy(xpath = "//b[normalize-space()='Order Placed!']") protected WebElement orderPlacedTitle;
}
