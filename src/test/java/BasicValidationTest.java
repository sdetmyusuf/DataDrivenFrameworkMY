import basepackage.BaseClassical;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.BasicValidation;

@Listeners({AllureTestNg.class})
public class BasicValidationTest extends BaseClassical {
    BaseClassical classicalBase =  new BaseClassical();
    BasicValidation basicValidation = new BasicValidation(classicalBase);

    @Test(description = "Validates the title of page")
    public void testValidateTitle() {
        basicValidation.validateTitle();
    }

    @Test(description = "Login with student credentials")
    public void loginWithStudentTest() {
        basicValidation.loginWithStudent("student", "Password123");
    }

    @Test(description = "Validates the description of the page")
    public void testValidateDescription() {
        basicValidation.validateDescription();
    }
}
