package pages;

import basepackage.BaseClassical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v125.page.model.WebAppManifest;

public class EComSignupPage {

    WebDriver driver = null;
    BaseClassical baseClassical = null;

    public EComSignupPage(BaseClassical baseClassical) {

        this.baseClassical = baseClassical;
        this.driver = baseClassical.driver;
    }

    By loginLink = By.xpath("//a[contains(text(), 'Signup')]");

    public void enterUserName(String userName) {
        // Code to enter first name
        baseClassical.clickElementWithByXPath(loginLink);

    }

}
