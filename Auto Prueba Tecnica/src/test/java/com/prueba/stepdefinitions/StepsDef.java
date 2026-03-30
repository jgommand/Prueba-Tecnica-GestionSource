package com.prueba.stepdefinitions;

import com.prueba.questions.web.ElTituloActual;
import com.prueba.questions.web.LaUrlActual;
import com.prueba.tasks.api.UpdateUser;
import com.prueba.tasks.api.RegisterUser;
import com.prueba.tasks.api.GetUsers;
import com.prueba.tasks.web.BuscarEnSelenium;
import com.prueba.tasks.web.IrADocumentation;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static net.serenitybdd.screenplay.actors.OnStage.*;
import static net.serenitybdd.screenplay.rest.questions.ResponseConsequence.seeThatResponse;

public class StepsDef {
    @Before
    public void setStage() {
        WebDriverManager.chromedriver().setup();
        OnStage.setTheStage(new OnlineCast());
    }


    @Managed(driver = "chrome")
    WebDriver driver;

    @Given("que el usuario consulta la API")
    public void setupApi() {
        theActorCalled("QA");
        theActorInTheSpotlight().can(
                CallAnApi.at("https://reqres.in")
        );
    }

    @Given("que el usuario navega a selenium.dev")
    public void setupWeb() {
        theActorCalled("QA");
        theActorInTheSpotlight().can(BrowseTheWeb.with(driver));
        BrowseTheWeb.as(theActorInTheSpotlight()).getDriver().manage().window().maximize();
        theActorInTheSpotlight().attemptsTo(
                Open.url("https://selenium.dev")
        );
    }

    @When("consulto la lista de usuarios")
    public void consultoUsuarios() {
        theActorInTheSpotlight().attemptsTo(
                GetUsers.list()
        );
    }

    @Then("el status code debe ser {int}")
    public void validarStatus(int statusCode) {
        theActorInTheSpotlight().should(
                seeThatResponse("Validar respuesta completa",
                        response -> {
                            response.log().all();

                            response.statusCode(statusCode);
                            response.body("data", notNullValue());
                            response.body("data.size()", greaterThan(0));
                            response.body("data[0].email", notNullValue());
                        }
                )
        );
    }
    @When("registro un usuario con email {string} y password {string}")
    public void registrarUsuario(String email, String password) {
        theActorInTheSpotlight().attemptsTo(
                RegisterUser.withData(email, password)
        );
    }

    @Then("el registro es exitoso con status {int}")
    public void validarRegistro(int statusCode) {
        theActorInTheSpotlight().should(
                seeThatResponse("Validar registro completo",
                        response -> {
                            response.log().all();

                            response.statusCode(statusCode);

                            // campos principales
                            response.body("id", notNullValue());
                            response.body("token", notNullValue());

                            // objeto meta
                            response.body("_meta", notNullValue());
                            response.body("_meta.powered_by", equalTo("ReqRes"));
                            response.body("_meta.variant", notNullValue());

                            // validación parcial de texto
                            response.body("_meta.message", containsString("Need more"));
                        }
                )
        );
    }
    @When("actualiza el usuario")
    public void actualizaElUsuario() {
        theActorInTheSpotlight().attemptsTo(UpdateUser.withData());
    }

    @Then("la actualizacion es exitosa con status {int}")
    public void validarActualizacion(int statusCode) {

        theActorInTheSpotlight().should(
                seeThatResponse(response -> response.log().all())
        );

        theActorInTheSpotlight().should(
                seeThatResponse(response -> {
                    response.statusCode(statusCode);
                    response.body("name", equalTo("morpheus"));
                    response.body("job", equalTo("zion resident"));
                    response.body("updatedAt", notNullValue());
                })
        );
    }

    @Then("la página principal muestra el título esperado")
    public void laPaginaPrincipalMuestraElTituloEsperado() {
        theActorInTheSpotlight().should(
                seeThat(ElTituloActual.es(), containsString("Selenium"))
        );
    }
    @When("el usuario ingresa al apartado Documentation")
    public void elUsuarioIngresaAlApartadoDocumentation() {
        theActorInTheSpotlight().attemptsTo(
                IrADocumentation.pagina()
        );
    }
    @Then("la página Documentation carga correctamente")
    public void laPaginaDocumentationCargaCorrectamente() {
        theActorInTheSpotlight().should(
                seeThat(LaUrlActual.es(), containsString("documentation"))
        );
    }
    @When("el usuario busca {string}")
    public void elUsuarioBusca(String texto) {
        theActorInTheSpotlight().attemptsTo(
                BuscarEnSelenium.por(texto)
        );
    }

    @Then("los resultados corresponden a la búsqueda {string}")
    public void losResultadosCorrespondenALaBusqueda(String texto) {
        theActorInTheSpotlight().should(
                seeThat(LaUrlActual.es(), equalTo("https://www.selenium.dev/documentation/grid/"))
        );
    }
}
