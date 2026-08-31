package basepackage;
//
//import org.example.DriverManager;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import java.util.Properties;
//
//public class BaseClass {
//
//    public static WebDriver driver;
//    public static Properties prop;
//    private boolean isBrowserLaunched = false;
//
//
//
//    public BaseClass() {
//
//        driver = initializeDriver("edge");
//
//        }
//
//        public WebDriver initializeDriver(String browser) {
//
//            if (browser.equalsIgnoreCase("chrome")) {
//                driver = DriverManager.createDriver(DriverManager.Browser.CHROME);
//            } else if (browser.equalsIgnoreCase("firefox")) {
//                driver = DriverManager.createDriver(DriverManager.Browser.FIREFOX);
//            } else if (browser.equalsIgnoreCase("edge")) {
//                driver = DriverManager.createDriver(DriverManager.Browser.EDGE);
//
//            } else {
//                System.out.println("Browser not recognized");
//            }
//
//            String url = prop.getProperty("baseUrl");
//            System.out.println(driver);
//
//            driver.get("https://www.google.com");

import org.example.DriverManager;
import org.openqa.selenium.WebDriver;

import java.util.Properties;

////            log.info("Launching the "+browser+" browser");
////            log.info("Application "+driver.getTitle()+" is opened....");
//            isBrowserLaunched = true;
//            return driver;
//        }
//
//}
//=======================New code-========================

public class BaseClass {

    public static WebDriver driver;
    public static Properties prop;
    private boolean isBrowserLaunched = false;

    public BaseClass() {
        driver = initializeDriver("edge"); // assign properly
    }

    public WebDriver initializeDriver(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = DriverManager.createDriver(DriverManager.Browser.CHROME);
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = DriverManager.createDriver(DriverManager.Browser.FIREFOX);
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = DriverManager.createDriver(DriverManager.Browser.EDGE);
        } else {
            System.out.println("Browser not recognized, defaulting to Chrome.");
            driver = DriverManager.createDriver(DriverManager.Browser.CHROME);
        }

        driver.manage().window().maximize(); // ensure browser is visible
        driver.get("https://www.google.com");
        System.out.println("Launching " + browser + " browser...");
        System.out.println("Application " + driver.getTitle() + " is opened.");
        isBrowserLaunched = true;

        return driver;
    }
}

