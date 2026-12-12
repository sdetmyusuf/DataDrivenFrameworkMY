package stepdefs;

import basepackage.BaseClassical;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

//    BaseClassical baseClassical;

    @Before
    public void setUp() {
        // Initialize driver before each scenario
        new BaseClassical();
        System.out.println("Driver initialized before scenario");
    }

    @After
    public void tearDown() {
        // Quit driver after each scenario
        if (BaseClassical.driver != null) {
            BaseClassical.driver.quit();
            System.out.println("Driver closed after scenario");
        }
    }
}
