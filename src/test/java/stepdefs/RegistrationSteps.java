//package stepdefs;
//
//import basepackage.BaseClassical;
//import io.cucumber.java.PendingException;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import pages.QAPlaygroungMain;
//import pages.RegistrationPageAll;
//
//public class RegistrationSteps {
//
//    BaseClassical  baseClassical =  new BaseClassical();
//    QAPlaygroungMain qaPlaygroungMain = new QAPlaygroungMain(baseClassical);
//    RegistrationPageAll registrationPageAll = new RegistrationPageAll(baseClassical);
//
//
//    @Given("I am on the registration page")
//    public void iAmOnTheRegistrationPage() {
//        qaPlaygroungMain.startPlayground();
//        qaPlaygroungMain.startSomePracticeModule("Forms");
//    }
//
//    @When("I fill in the registration form with valid data")
//    public void iFillInTheRegistrationFormWithValidData() {
//
//        registrationPageAll.selectCountry("United States");
//        registrationPageAll.enterCityName("New York");
//        System.out.println("I fill in the registration form with valid data");
//    }
//
//    @And("I submit the registration form")
//    public void iSubmitTheRegistrationForm() {
//        // Write code here that turns the phrase above into concrete actions
//       System.out.println("I submit the registration form");
//    }
//
//    @Then("I should see a confirmation message indicating successful registration")
//    public void iShouldSeeAConfirmationMessageIndicatingSuccessfulRegistration() {
//       System.out.println("I should see a confirmation message indicating successful registration");
//    }
//}

//=========================================================================
package stepdefs;

import basepackage.BaseClassical;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.QAPlaygroungMain;
import pages.RegistrationPageAll;

public class RegistrationSteps {

    // Use already initialized driver from Hooks
    QAPlaygroungMain qaPlaygroungMain = new QAPlaygroungMain(new BaseClassical());
    RegistrationPageAll registrationPageAll = new RegistrationPageAll(new BaseClassical());

    @Given("I am on the registration page")
    public void iAmOnTheRegistrationPage() {
        try {
//            Thread.sleep(3000);

//        qaPlaygroungMain.startPlayground();
            Thread.sleep(5000);;
        qaPlaygroungMain.startSomePracticeModule("Forms");
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @When("I fill in the registration form with valid data")
    public void iFillInTheRegistrationFormWithValidData() {
        registrationPageAll.selectCountry("IN");
        registrationPageAll.enterCityName("Sydney");
        System.out.println("I fill in the registration form with valid data");
    }

    @And("I submit the registration form")
    public void iSubmitTheRegistrationForm() {
        System.out.println("I submit the registration form");
    }

    @Then("I should see a confirmation message indicating successful registration")
    public void iShouldSeeAConfirmationMessageIndicatingSuccessfulRegistration() {
        System.out.println("I should see a confirmation message indicating successful registration");
    }
}
