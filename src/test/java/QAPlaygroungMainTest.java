import basepackage.BaseClassical;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.BasicValidation;
import pages.QAPlaygroungMain;

@Listeners({AllureTestNg.class})
public class QAPlaygroungMainTest extends BaseClassical {

    BaseClassical classicalBase =  new BaseClassical();
    QAPlaygroungMain qAPlaygroungMain = new QAPlaygroungMain(classicalBase);
    BasicValidation basicValidation = new BasicValidation(classicalBase);

    @Test(description = "Start the playground")
    public void testStartPlayground() {
        qAPlaygroungMain.startPlayground();
        basicValidation.validateTitle();
    }

    @Test(description = "Start a practice module")
    public void testStartSomePracticeModule() {
        qAPlaygroungMain.startSomePracticeModule("Forms");
    }


}
