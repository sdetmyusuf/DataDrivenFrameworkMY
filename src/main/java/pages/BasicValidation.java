package pages;

import basepackage.BaseClassical;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.LoggerUtil;

public class BasicValidation {
    BaseClassical classicalBase = null;
    WebDriver driver = null;
//######################### WEBELEMENTS ##########################################
    @FindBy(xpath = "//input[@id='username']")
    WebElement userName;
    @FindBy(xpath = "//input[@id='password']")
    WebElement passwordField;
    @FindBy(xpath = "//button[@id='submit']")
    WebElement submitButton;

    public BasicValidation(BaseClassical classicalBase) {
        this.classicalBase = classicalBase;
        this.driver = BaseClassical.driver;
        PageFactory.initElements(driver, this);
    }



    public void validateTitle() {
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
    }

    public  void loginWithStudent(String username, String password) {
        LoggerUtil.info("Entering username: " + username);
        userName.sendKeys(username);
        LoggerUtil.info("Entering password");
        passwordField.sendKeys(password);
        LoggerUtil.info("Clicking submit button");
        submitButton.click();
    }

    public void validateDescription() {

    }
}
