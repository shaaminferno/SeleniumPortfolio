package stepDefinitions;

import POM.FormFillingPage;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;

import static baseClassFactory.BaseClassFactory.driver;

public class FormFillingSteps {

    Scenario scenario;

    @Given("I fill the name field in the form")
    public void i_fill_the_name_field_in_the_form() throws Exception {
        FormFillingPage formFillingPage = new FormFillingPage(driver.get());
        formFillingPage.nameFill();
    }
}
