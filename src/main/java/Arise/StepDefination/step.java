package Arise.StepDefination;

import Arise.POM.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class step {
    LoginPage lp = new LoginPage();

    @Given("navigate to login page")
    public void navigate_to_login_page() {
        lp.login();
    }

    @When("enter username and password")
    public void enter_username_and_password(DataTable table) {
        String Username = table.asMaps().get(0).get("username");
        String Password = table.asMaps().get(0).get("password");
        lp.credentials(Username, Password);
    }

    @Then("verify login status")
    public void verify_login_status(DataTable table) {
        String text=table.asMaps().get(0).get("text");
        System.out.println(text);
        lp.verify(text);


    }

}
