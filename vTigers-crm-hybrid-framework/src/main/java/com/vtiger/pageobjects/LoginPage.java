package com.vtiger.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {
	/* * This class will contain all the elements and business libraries related to login page
	 * 1. WebElements
	 */
	//1. Initialize the driver and create a constructor to initialize the elements
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//2. WebElements Locators
	@FindBy(name = "user_name") private WebElement username;
	
	@FindBy(name = "user_password") private WebElement password;
	
	@FindBy(id = "submitButton") private WebElement loginButton ;
	
	@FindBy(linkText = "vtiger") private WebElement vtigerRedirectProductLink;
	
	@FindBy(linkText = "Read License") private WebElement licenseLink;
	
	@FindBy(linkText = "Privacy Policy") private WebElement privacyPolicyLink;
	
	//2.1 The mobile and desktop application has same login page, but the locators are different, so we can use @FindAll to handle this scenario
	@FindBy(xpath = "//a[contains(@href,'Outlook')]//img[@alt='Outlook Plugin']") 
	private WebElement outlookPluginLink; //Combined both image and link locator to have the best sturdy locator for this element.

	@FindBy(xpath = "//a[contains(@href,'Exchange')]//img[@alt='Exchange Connector']")
	private WebElement exchangeConnectorLink; //Again Combined both image and link locator to have the best sturdy locator for this element.
	
	//2.2 The mobile application has two links for App Store, one with QR code and another with image, so we can use @FindBy to handle this scenario
	@FindBy(css = "a[href*='itunes'] img[src*='AppStoreQRCode']") private WebElement appStoreQRCodeLink; //This is unique and sturdy by itself
	
	@FindBy(css = "a[href = 'itunes'] img[src = 'AppStore.png']") 
	private WebElement appStoreLink; //Used 'AppStore.png' instead of 'AppStore' to have unique locator for this element, as there are multiple links with 'AppStore' in the href attribute.
	
	//2.3 The Social Links present at the bottom of the login page, and they have same class name, so we can use @FindAll to handle this scenario
	//Furthermore, we will use a hybrid locator strategy going forward. We will use List → for validation, and loops. Individual Locators → for critical actions
	@FindBy(xpath = "//td[@class='communityLinks']//a") //Preferred xpath over css Selector here. Personal preference only. 
	private List<WebElement> socialLinks; //This will be used for validation and loops, as there are multiple links with same class name.
	
	//Now all the individual social link locators for critical actions
	/**
	 * Brief tutorial on different locator strenghts. I will assign multiple locators for the same element, and will explain the strength of each locator and why I have chosen a particular locator for critical actions.
	 * 1. //td[@class='communityLinks']//a[contains(@href,'facebook.com')] **Good locator as it anchors the link with its parent element and also uses the href attribute which is less likely to change. It is sturdy and should work well for critical actions.
	 * 2. //img[@alt='Facebook'] **Extremely weak & brittle, but clean. Brittle as it locates an image, but may fail localization.
	 * 3. //td[@class='communityLinks']//a[contains(@href,'facebook.com')] ** This is another good & studry locator, but I have chosen the first one as it is more specific with the use of 'contains' function, which makes it more resilient to changes in the href attribute.
	 * 4. //td[@class='communityLinks']//a[.//img[@alt='Facebook']] **The most complex but sturdiest locator as it combines the strength of both the parent element and the image, making it highly resilient to changes in the DOM structure or attributes. It is my preferred locator for critical actions, but I have chosen the first one for its simplicity and good balance of strength and maintainability.
 	 */
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'facebook.com')]") private WebElement facebookSocialLink;
	
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'twitter.com')]") private WebElement twitterSocialLink;
	
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'linkedin.com')]") private WebElement linkedinSocialLink;
	
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'youtube.com')]") private WebElement youtubeSocialLink;
	
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'wiki')]") private WebElement vtigerWikiSocialLink;
	
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'forums')]") private WebElement vtigerForumsSocialLink;
	
	@FindBy(xpath = "//td[@class='communityLinks']//a[contains(@href,'blog')]") private WebElement vtigerBlogSocialLink;
	
	//3. Getters for WebElements
	public WebElement getUsername() {
		return username;
	}
	
	public WebElement getPassword() {
		return password;
	}
	
	public WebElement getLoginButton() {
		return loginButton;
	}
	
	public WebElement getVtigerRedirectProductLink() {
		return vtigerRedirectProductLink;
	}
	
	public WebElement getLicenseLink() {
		return licenseLink;
	}
	
	public WebElement getPrivacyPolicyLink() {
		return privacyPolicyLink;
	}
	
	public WebElement getOutlookPluginLink() {
		return outlookPluginLink;
	}
	
	public WebElement getExchangeConnectorLink() {
		return exchangeConnectorLink;
	}
	
	public WebElement getAppStoreQRCodeLink() {
		return appStoreQRCodeLink;
	}
	
	public WebElement getAppStoreLink() {
		return appStoreLink;
	}
	
	public List<WebElement> getSocialLinks() {
		return socialLinks;
	}
	
	public WebElement getFacebookSocialLink() {
		return facebookSocialLink;
	}
	
	public WebElement getTwitterSocialLink() {
		return twitterSocialLink;
	}
	
	public WebElement getLinkedinSocialLink() {
		return linkedinSocialLink;
	}
	
	public WebElement getYoutubeSocialLink() {
		return youtubeSocialLink;
	}
	
	public WebElement getVtigerWikiSocialLink() {
		return vtigerWikiSocialLink;
	}
	
	public WebElement getVtigerForumsSocialLink() {
		return vtigerForumsSocialLink;
	}
	
	public WebElement getVtigerBlogSocialLink() {
		return vtigerBlogSocialLink;
	}
	
	//4. Business Library/Logic for vTiger CRM Login Page
	public void loginToCRM(String username, String password) {
		getUsername().sendKeys(username);
		getPassword().sendKeys(password);
		getLoginButton().click();
	}
	
	

}
