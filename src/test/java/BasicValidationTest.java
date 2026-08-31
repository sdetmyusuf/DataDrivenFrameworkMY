import basepackage.BaseClassical;
import org.testng.annotations.Test;
import pages.BasicValidation;

public class BasicValidationTest extends BaseClassical {
    BaseClassical classicalBase =  new BaseClassical();
    BasicValidation basicValidation = new BasicValidation(classicalBase);

    @Test
    public void testValidateTitle() {
        basicValidation.validateTitle();
    }

    @Test
    public void testValidateDescription() {
        basicValidation.validateDescription();
    }
}
