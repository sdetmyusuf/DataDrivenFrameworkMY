package pages;

import basepackage.BaseClassical;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QAPlaygroungMain {

    WebDriver driver = null;
    BaseClassical baseClassical = null;

    @FindBy(xpath = "//span[contains(text(), 'Start Practicing Free')]")
    WebElement playgroundLink;
    @FindBy(xpath = "//a//div//h3[contains(text(), 'Dropdowns')]")
    WebElement practiceDropdowns;
    public String practiceModuleXpath = "//a//div//h3[contains(text(), '%s')]";

    public QAPlaygroungMain (BaseClassical baseClassical ) {
            this.baseClassical = baseClassical;
            this.driver = BaseClassical.driver;
            PageFactory.initElements(driver, this);
    }

    public void startPlayground() {
        baseClassical.clickElementWithByWebElement(playgroundLink);
    }

    public void startSomePracticeModule(String moduleName) {
        baseClassical.clickElementWithParamsStale(practiceModuleXpath, moduleName);
        System.out.println("Clicked on practice module: " + moduleName);
    }

}
