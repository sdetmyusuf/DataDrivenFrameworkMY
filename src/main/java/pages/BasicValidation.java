package pages;

import basepackage.BaseClassical;
import org.openqa.selenium.WebDriver;

public class BasicValidation {
    BaseClassical classicalBase = null;
    WebDriver driver = null;

    public BasicValidation(BaseClassical classicalBase) {
        this.classicalBase = classicalBase;
        this.driver = BaseClassical.driver;
    }


    public void validateTitle() {
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
    }

    public void validateDescription() {

    }
}
