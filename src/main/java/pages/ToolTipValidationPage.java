package pages;

import basepackage.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.ILoggerFactory;

public class ToolTipValidationPage {
     WebDriver driver = null;
     BaseClass baseClass= null;

 public  ToolTipValidationPage(BaseClass baseClass) {
     this.baseClass = baseClass;
     this.driver = baseClass.driver;
 }

 WebElement googleTooltip = driver.findElement(By.xpath("(//*[@id='page']//a[@href='https://www.guru99.com/'])[1]"));

 public void clickTooltip() {
     googleTooltip.click();
     String hrefOfGoogle = googleTooltip.getAttribute("href");
     System.out.println(hrefOfGoogle);
 }
}
