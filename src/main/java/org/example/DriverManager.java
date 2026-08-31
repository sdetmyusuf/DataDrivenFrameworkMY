package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverManager {
    // Simple enum to select browser; you can extend to read from system properties or config
    public enum Browser {
        CHROME,
        FIREFOX,
        EDGE
    }

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static Browser defaultBrowser = Browser.FIREFOX;

    public static synchronized void setDefaultBrowser(Browser b) {
        defaultBrowser = b;
    }

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            DRIVER.set(createDriver(defaultBrowser));
        }
        return DRIVER.get();
    }

    public static WebDriver createDriver(Browser browser) {
        switch (browser) {
            case CHROME:
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--remote-allow-orogins=*");
                chromeOptions.addArguments("start-maximized");
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver(chromeOptions);
            case FIREFOX:
                FirefoxOptions firefoxOps = new FirefoxOptions();
                firefoxOps.addArguments("--start-maximized");
                firefoxOps.addArguments("--remote-allow-orogins=*");
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver(firefoxOps);
            case EDGE:
                String edgepath = System.getProperty("user.dir")
                        + "\\src\\main\\resources\\drivers\\edge\\msedgedriver.exe";
                System.setProperty("webdriver.edge.driver", edgepath);
                EdgeOptions edgeoptions = new EdgeOptions();
                edgeoptions.setBinary("C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe");

                edgeoptions.addArguments("--remote-allow-orogins=*");
                edgeoptions.addArguments("start-maximized");
                return new EdgeDriver(edgeoptions);

            default:
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();
        }
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                // ignore errors on quit
            }
            DRIVER.remove();
        }
    }
}
