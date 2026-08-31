package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.PropertyReader;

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
        driver.get(PropertyReader.get("base.url"));
        return driver;
    }
}
