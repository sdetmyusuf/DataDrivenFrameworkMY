package basepackage;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.PropertyReader;

import javax.swing.*;
import java.time.Duration;
import java.util.Properties;

public class BaseClassical {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Properties prop;

    public BaseClassical () {
//        prop = new Properties();
//        prop.load(getClass().getClassLoader().getResourceAsStream("config.properties"));

        String browser = PropertyReader.get("browser");

        launchBrowser(browser);
    }

    public WebDriver launchBrowser(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
//            options.addArguments("--headless");
            driver =  new ChromeDriver(options);

            // Initialize Chrome driver
        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-gpu");
            driver =  new FirefoxDriver(options);
            // Initialize Firefox driver
        } else if (browser.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-gpu");

            driver =  new EdgeDriver(options);
            // Initialize Edge driver
        } else {
            System.out.println("Browser not recognized");
        }
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get(PropertyReader.get("base.url"));
        return driver;
    }

    public WebElement clickElementWithParams(String xpath, String value) {
        String formattedXpath = String.format(xpath, value);
        System.out.println("Clicking on the formattedXpath ----->"+formattedXpath);
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(formattedXpath)));
        element.click();
        return element;
    }

    public WebElement clickElementWithParamsStale(String xpath, String value) {
        String formattedXpath = String.format(xpath, value);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = null;
        try {
            element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(formattedXpath)));
            element.click();
        } catch (StaleElementReferenceException e) {
            element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(formattedXpath)));
            element.click();
        }
        return element;
    }


    public WebElement clickElementWithByXPath(By xpath) {
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        element = wait.until(ExpectedConditions.elementToBeClickable(xpath));
        element.click();
        return element;
    }

    public WebElement clickElementWithByWebElement(WebElement xpath) {
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        element = wait.until(ExpectedConditions.elementToBeClickable(xpath));
        element.click();
        return element;
    }

    public WebElement selectDropDownWebElement (WebElement xpath, String value) {
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        element = wait.until(ExpectedConditions.elementToBeClickable(xpath));
        element = wait.until(ExpectedConditions.visibilityOf(xpath));
        Select select = new Select(element);
        select.selectByValue(value);
        return element;
    }

    public WebElement selectDropDownWithBYClass(By locator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);
        actions.scrollToElement(driver.findElement(locator)).perform();
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

        Select select = new Select(element);
        select.selectByValue(value);
        return element;
    }


    public WebElement enterTextWebElement(WebElement xpath, String value) {
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        element = wait.until(ExpectedConditions.elementToBeClickable(xpath));
        element = wait.until(ExpectedConditions.visibilityOf(xpath));
        element.sendKeys(value);
        return element;
    }

    public WebElement scrollDownWebtoElementUsingJS(WebElement xpath) {
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        element = wait.until(ExpectedConditions.visibilityOf(xpath));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        return element;
    }




}
