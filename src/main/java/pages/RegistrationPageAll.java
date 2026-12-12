package pages;

import basepackage.BaseClassical;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPageAll {

    WebDriver driver = null;
    BaseClassical baseClassical = null;

    @FindBy(xpath = "//select[@id = 'country']")
    WebElement countrySelect;
    @FindBy(xpath = "//input[@id='city']")
    WebElement citySelect;

    By countrySelectBy = By.xpath("//select[@id = 'country']");


    public  RegistrationPageAll (BaseClassical baseClassical) {
        this.baseClassical = baseClassical;
        this.driver = baseClassical.driver;
        PageFactory.initElements(driver, this);
    }

    public void selectCountry(String countryName) {
        baseClassical.scrollDownWebtoElementUsingJS(countrySelect);
        baseClassical.selectDropDownWithBYClass(countrySelectBy, countryName);
    }

    public void enterCityName(String cityName) {
        baseClassical.scrollDownWebtoElementUsingJS(citySelect);
        baseClassical.enterTextWebElement(citySelect, cityName);
    }



}
