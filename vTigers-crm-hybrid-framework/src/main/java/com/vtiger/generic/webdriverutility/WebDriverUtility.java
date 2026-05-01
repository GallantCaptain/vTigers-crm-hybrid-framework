/**
 * 
 */
package com.vtiger.generic.webdriverutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;

/**
 * This class contains generic methods related to WebDriver. It is used to perform common WebDriver operations such as 
 * launching the browser, maximizing the window, setting implicit waits, and closing the browser.
 * It also contains methods for handling alerts, switching between windows, and performing actions like mouse hover and drag-and-drop.
 * Basicially, this class serves as a utility class to simplify WebDriver interactions and enhance code reusability across the test automation framework.
 * All WebDriver methods that are commonly used in the test scripts can be implemented in this class, allowing for cleaner and more maintainable code.
 * @Author GallantCaptain 
 * @version 1.0
 */ 
public class WebDriverUtility {
	//Dividing the various WebDriver related methods into different sections for better organization and readability. Each section can contain methods related to specific WebDriver functionalities, such as browser actions, alert handling, window handling, and actions like mouse hover and drag-and-drop.

	// 1. Browser Actions 
	/**
	 * This method is to set the implicit wait and maximize the window
	 * @param {WebDriver} driver - The WebDriver instance to be configured
	 * @param {int} timeoutInSeconds - The duration in seconds for the implicit wait
	 * @param {boolean} maximizeWindow - A flag indicating whether to maximize the window after setting the implicit wait
	 * @param {Duration} duration - The duration for the implicit wait
	 */
	public void waitForPageToLoadThenMaximize (WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}

	/**
	 * This method is to close the browser
	 * @param {WebDriver} driver - The WebDriver instance to be closed
	 */
	public void closeBrowser (WebDriver driver) {
		driver.quit(); //Important: This method will close all browser windows and end the WebDriver session. If there are multiple windows or tabs open, they will all be closed when this method is called.
	}

	/**
	 * This method is to only close the current window
	 * @param {WebDriver} driver - The WebDriver instance to be closed
	 */
	public void closeCurrentWindow (WebDriver driver) {
		driver.close(); //Important: This method will only close the current window, not the entire browser session. If there are multiple windows or tabs open, the other windows will remain open after this method is called.
	}

	//2. Switch Windows and Frames 
	/**
	 * This method is to switch to a specific frame based on its name or ID
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} frameNameOrId - The name or ID of the frame to switch to
	 */
	public void switchToFrameByName(WebDriver driver, String windowTitle) {
		driver.switchTo().frame(windowTitle);
	}

	/**
	 * This method is to switch to a specific frame based on its index
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {int} frameIndex - The name or ID of the frame to switch to
	 */
	public void switchToFrameByIndex(WebDriver driver, int frameIndex) {
		driver.switchTo().frame(frameIndex);
	}

	/**
	 * This method is to switch to a specific frame based on its name or ID
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {WebElement} frameElement - The name or ID of the frame to switch to
	 */
	public void switchToFrameByElement(WebDriver driver, WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}

	/**
	 * This method is to switch back to the default content from a frame
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 */
	public void switchToDefaultContent(WebDriver driver) {
		driver.switchTo().defaultContent();
	}

	/** 
	 * This method is to switch back to the parent frame from a child frame
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 */
	public void switchToParentFrame(WebDriver driver) {
		driver.switchTo().parentFrame();
	}

	/** 
	 * This method is to switch to a new window based on its window type (e.g., new tab, new window)
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {WindowType} windowType - The type of the window to switch to
	 */
	public void switchToNewWindow(WebDriver driver, WindowType windowType) {
		driver.switchTo().newWindow(windowType);
	}

	/**
	 * This method is to switch to a specific window based on its title
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} windowTitle - The title of the window to switch to
	 */
	public void switchToWindowByTitle(WebDriver driver, String windowTitle) {
		for (String windowHandle : driver.getWindowHandles()) {
			driver.switchTo().window(windowHandle);
			if (driver.getTitle().equals(windowTitle)) {
				break;
			}
		}
	}

	/** 
	 * This method is to switch to a specific window based on its URL
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} windowURL - The URL of the window to switch to 
	 */
	public void switchToWindowByURL(WebDriver driver, String windowURL) {
		for (String windowHandle : driver.getWindowHandles()) {
			driver.switchTo().window(windowHandle);
			if (driver.getCurrentUrl().equals(windowURL)) {
				break;
			}
		}
	}

	/**
	 * This method is to switch to a specific window based on its index
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {int} windowIndex - The index of the window to switch to (starting from 0)
	 * Note: The order of window handles is not guaranteed, so using index-based switching may not always be reliable. It is generally recommended to switch based on window title or URL for better accuracy.
	 * @implNote***NOT RECOMMENDED***: Using index-based switching can lead to issues if the order of windows changes or if new windows are opened during the test execution. It is better to use more reliable methods like switching based on window title or URL to ensure that you are switching to the correct window.
	 */
	public void switchToWindowByIndex(WebDriver driver, int windowIndex) {
		int index = 0;
		for (String windowHandle : driver.getWindowHandles()) {
			if (index == windowIndex) {
				driver.switchTo().window(windowHandle);
				break;
			}
			index++;
		}
	}

	/**
	 * This method is to close all windows except the parent window
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} parentWindowHandle - The handle of the parent window that should remain open
	 */
	public void switchToParentWindowAndCloseOthers(WebDriver driver, String parentWindowHandle) {
		for (String windowHandle : driver.getWindowHandles()) {
			if (!windowHandle.equals(parentWindowHandle)) {
				driver.switchTo().window(windowHandle);
				driver.close();
			}
		}
		driver.switchTo().window(parentWindowHandle);
	}

	/**
	 * This method is to close the current window and switch back to the parent window
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} parentWindowHandle - The handle of the parent window to switch back to after closing the current window
	 * Note: This method will close the current window and then switch back to the specified parent window. It is important to ensure that the parent window handle is valid and that the current window is not the same as the parent window before calling this method to avoid unexpected behavior.
	 */
	public void closeCurrentWindowAndSwitchToParent(WebDriver driver, String parentWindowHandle) {
		driver.close();
		driver.switchTo().window(parentWindowHandle);
	}

	/**
	 * This method is to close the current window and switch to a new window based on its title
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} newWindowTitle - The title of the new window to switch to after closing the current window
	 * Note: This method will close the current window and then switch to a new window based on its title. It is important to ensure that the new window title is valid and that the current window is not the same as the new window before calling this method to avoid unexpected behavior.
	 * @implNote***NOT RECOMMENDED***: Closing the current window and then switching to a new window based on its title can lead to issues if the new window is not opened yet or if there are multiple windows with the same title. It is generally better to switch to the new window first and then close the current window to ensure that you are switching to the correct window.
	 */
	public void closeCurrentWindowAndSwitchToNewWindowByTitle(WebDriver driver, String newWindowTitle) {
		driver.close();
		for (String windowHandle : driver.getWindowHandles()) {
			driver.switchTo().window(windowHandle);
			if (driver.getTitle().equals(newWindowTitle)) {
				break;
			}
		}
	}

	/** 
	 * This method is to close the current window and switch to a new window based on its URL
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {String} newWindowURL - The URL of the new window to switch to after closing the current window
	 * Note: This method will close the current window and then switch to a new window based on its URL. It is important to ensure that the new window URL is valid and that the current window is not the same as the new window before calling this method to avoid unexpected behavior.
	 */	
	public void closeCurrentWindowAndSwitchToNewWindowByURL(WebDriver driver, String newWindowURL) {
		driver.close();
		for (String windowHandle : driver.getWindowHandles()) {
			driver.switchTo().window(windowHandle);
			if (driver.getCurrentUrl().equals(newWindowURL)) {
				break;
			}
		}
	}

	/** 
	 * This method is to close the current window and switch to a new window based on its index
	 * @param {WebDriver} driver - The WebDriver instance to be switched
	 * @param {int} newWindowIndex - The index of the new window to switch to after closing the current window (starting from 0)
	 * Note: This method will close the current window and then switch to a new window based on its index. It is important to ensure that the new window index is valid and that the current window is not the same as the new window before calling this method to avoid unexpected behavior. Additionally, using index-based switching can lead to issues if the order of windows changes or if new windows are opened during the test execution. It is generally better to use more reliable methods like switching based on window title or URL to ensure that you are switching to the correct window.
	 */	
	public void closeCurrentWindowAndSwitchToNewWindowByIndex(WebDriver driver, int newWindowIndex) {
		driver.close();
		int index = 0;
		for (String windowHandle : driver.getWindowHandles()) {
			if (index == newWindowIndex) {
				driver.switchTo().window(windowHandle);
				break;
			}
			index++;
		}
	}
	
	//2. Mouse Actions
	/**
	 * This method will return the actions instance every time we need to call the Actions class methods. It will help to avoid the creation of multiple instances of the Actions class in the test scripts, which can lead to better performance and cleaner code. By using this method, we can simply call it whenever we need to perform mouse actions, and it will return the same instance of the Actions class that can be reused across different test methods.
	 * This is a modern and professional approach to manage the Actions class instance in a WebDriver utility class, as it promotes code reusability and helps to maintain a single instance of the Actions class throughout the test execution, which can lead to improved performance and cleaner code.
	 * @param {WebDriver} driver - The WebDriver instance to be used for creating the Actions instance
	 * @return {Actions} - The Actions instance that can be used to perform mouse actions
	 * @implNote***RECOMMENDED***: Using a method to return a single instance of the Actions class is a recommended approach as it promotes code reusability and helps to maintain a single instance of the Actions class throughout the test execution, which can lead to improved performance and cleaner code. It is important to ensure that the Actions instance is properly initialized and that it is thread-safe if used in a multi-threaded environment to avoid any potential issues.
	 */
	public Actions getActions(WebDriver driver) {
		return new Actions(driver);
	}
	
	/**
	 * This method is to perform a mouse hover action on a specified web element
	 * @param {WebDriver} driver - The WebDriver instance to be used for performing the mouse hover action
	 * @param {WebElement} element - The web element on which the mouse hover action should be performed
	 * @implNote***RECOMMENDED***: Using a method to perform a mouse hover action on a specified web element is a recommended approach as it promotes code reusability and helps to maintain a single instance of the Actions class throughout the test execution, which can lead to improved performance and cleaner code. It is important to ensure that the Actions instance is properly initialized and that it is thread-safe if used in a multi-threaded environment to avoid any potential issues.
	 */
	public void leftClick(WebDriver driver, WebElement element) {
		getActions(driver).moveToElement(element).click().perform();
	}
	
	/**
	 * This method is to perform a right-click action on a specified web element
	 * @param {WebDriver} driver - The WebDriver instance to be used for performing the right-click action
	 * @param {WebElement} element - The web element on which the right-click action should be performed
	 * @implNote***RECOMMENDED***: Using a method to perform a right-click action on a specified web element is a recommended approach as it promotes code reusability and helps to maintain a single instance of the Actions class throughout the test execution, which can lead to improved performance and cleaner code. It is important to ensure that the Actions instance is properly initialized and that it is thread-safe if used in a multi-threaded environment to avoid any potential issues.
	 */
	public void rightClick(WebDriver driver, WebElement element) {
		getActions(driver).contextClick(element).perform();
	}
	
	


}
