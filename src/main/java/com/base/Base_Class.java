package com.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base_Class {
	
	public static WebDriver driver;
	
	protected static  WebDriver launchBrowser(String browserName) {
		try {
			if(browserName.equalsIgnoreCase("chrome")) {
				driver=new ChromeDriver();
			}
			else if(browserName.equalsIgnoreCase("Edge")) {
				driver =new EdgeDriver();	
			}	
		}
		catch(Exception e) {
			Assert.fail("ERROR : OCCURE LAUNCH BROWSER");
		
		}
		driver.manage().window().maximize();
		return driver;
	}
	protected static void launchUrl(String url) {
		try {
			driver.get(url);
		} catch(Exception e) {
			Assert.fail("ERROR ; OCCUR DURING URL");
		}
	}
	protected static void browserTermination() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR: Occurred during quit()");
		}
		
	}
	 protected static void browserTermination1() {
	        try {
	            driver.quit();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING BROWSER TERMINATION");
	        }
	    }
	 protected static void passInput(WebElement element, String value) {
	        try {
	            element.sendKeys(value);
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING VALUE PASSING");
	        }
	    }
	 protected static void clickOnElement(WebElement element) {
	        try {
	            element.click();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING ELEMENT CLICK");
	        }
	    }
		
	 protected static void selectByValues(WebElement element, String type, String value) {
	        try {
	            Select select = new Select(element);
	            if (type.equalsIgnoreCase("text")) {
	                select.selectByVisibleText(value);
	            } else if (type.equalsIgnoreCase("index")) {
	                select.selectByIndex(Integer.parseInt(value));
	            } else if (type.equalsIgnoreCase("value")) {
	                select.selectByValue(value);
	            }
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING VALUE SELECTING");
	        }
	    }
	 protected static void deselectByValues(WebElement element, String type, String value) {
	        try {
	            Select select = new Select(element);
	            if (type.equalsIgnoreCase("text")) {
	                select.deselectByVisibleText(value);
	            } else if (type.equalsIgnoreCase("index")) {
	                select.deselectByVisibleText(type);
	            } else if (type.equalsIgnoreCase("value")) {
	                select.deselectByVisibleText(type);
	            }
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING VALUE DESELECTING");
	        }
	    }
	 protected static void windowHandles(int num) {
	        try {
	            List<String> allWindow = new ArrayList<>(driver.getWindowHandles());
	            driver.switchTo().window(allWindow.get(num));
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING WINDOW HANDLING");
	        }
	    }
	 protected static void navigateTo(String url) {
	        try {
	            driver.navigate().to(url);
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING NAVIGATION TO URL");
	        }
	    }
	 protected static void navigateBack() {
	        try {
	            driver.navigate().back();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING NAVIGATION BACK");
	        }
	    }
	 protected static void navigateForward() {
	        try {
	            driver.navigate().forward();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING NAVIGATION FORWARD");
	        }
	    }
	 protected static void navigateRefresh() {
	        try {
	            driver.navigate().refresh();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING PAGE REFRESH");
	        }
	    }
	 
	  protected static String getTitle() {
	        try {
	            return driver.getTitle();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING TITLE FETCH");
	        }
	        return null;
	    }

	  protected static String getCurrentUrl() {
	        try {
	            return driver.getCurrentUrl();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING URL FETCH");
	        }
	        return null;
	    }
	  protected static String getText(WebElement element) {
	        try {
	            return element.getText();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING TEXT FETCH");
	        }
	        return null;
	    }
	  protected static String getAttribute(WebElement element, String attribute) {
	        try {
	            return element.getAttribute(attribute);
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING ATTRIBUTE FETCH");
	        }
	        return null;
	    }
	  protected static void clickCheckBox(WebElement element) {
	        try {
	            if (!element.isSelected()) {
	                element.click();
	            }
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING CHECKBOX CLICK");
	        }
	    }
	  protected static boolean isDisplayed(WebElement element) {
	        try {
	            return element.isDisplayed();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING DISPLAY CHECK");
	        }
	        return false;
	    }
	  protected static boolean isEnabled(WebElement element) {
	        try {
	            return element.isEnabled();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING ENABLE CHECK");
	        }
	        return false;
	    }
	  protected static boolean isSelected(WebElement element) {
	        try {
	            return element.isSelected();
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING SELECTION CHECK");
	        }
	        return false;
	    }
	  protected static void waitForElement(WebElement element, int seconds) {
	        try {
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	            wait.until(ExpectedConditions.visibilityOf(element));
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING WAIT");
	        }
	    }
	  protected static void takeScreenshot(String fileName) {
	        try {
	            TakesScreenshot ts = (TakesScreenshot) driver;
	            File source = ts.getScreenshotAs(OutputType.FILE);
	            FileHandler.copy(source, new File("C:\\Users\\GOWTHAM\\eclipse-workspace\\Maven_Project\\Screenshot" + fileName + ".png"));
	        } catch (IOException e) {
	            Assert.fail("ERROR : OCCUR DURING SCREENSHOT");
	        }
	    }
	  
	  protected static void scrollDown() {
	        try {
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("window.scrollBy(0,500)");
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING SCROLL DOWN");
	        }
	    }
	  protected static void scrollUp() {
	        try {
	            JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("window.scrollBy(0,-500)");
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING SCROLL UP");
	        }
	    }
	  protected static void handleAlert(String action) {
	        try {
	            Alert alert = driver.switchTo().alert();
	            if (action.equalsIgnoreCase("accept")) {
	                alert.accept();
	            } else if (action.equalsIgnoreCase("dismiss")) {
	                alert.dismiss();
	            }
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING ALERT HANDLING");
	        }
	    }
	  
	  protected static void robotEnter() throws AWTException {
	        Robot robot = new Robot();
	        robot.keyPress(KeyEvent.VK_ENTER);
	        robot.keyRelease(KeyEvent.VK_ENTER);
	    }
	  protected static void performAction(WebElement element, String actionType) {
	        try {
	            Actions act = new Actions(driver);
	            if (actionType.equalsIgnoreCase("move")) {
	                act.moveToElement(element).perform();
	            } else if (actionType.equalsIgnoreCase("doubleclick")) {
	                act.doubleClick(element).perform();
	            } else if (actionType.equalsIgnoreCase("rightclick")) {
	                act.contextClick(element).perform();
	            } else if (actionType.equalsIgnoreCase("click")) {
	                act.click(element).perform();
	            }
	        } catch (Exception e) {
	            Assert.fail("ERROR : OCCUR DURING ACTION OPERATION");
	        } 
	    }
	  
	}



		
		

		
