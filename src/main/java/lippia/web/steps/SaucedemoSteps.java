package lippia.web.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.SaucedemoService;

public class SaucedemoSteps {
    @Given("^El cliente esta en la pagina de saucedemo")
    public void home() {
        SaucedemoService.navegarWeb();
    }

    @When("^El cliente ingresa las credenciales validas")
    public void login() {
        SaucedemoService.ingresarNombreDeUsuario("zmxnvzx");
    }

    @Then("^El cliente verifica que inicio sesion correctamente")
    public void verifyLogin() {

    }
}
