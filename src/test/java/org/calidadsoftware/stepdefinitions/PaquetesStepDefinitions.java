package org.calidadsoftware.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import org.calidadsoftware.tasks.ConsultarPaquetePorCodigo;
import org.calidadsoftware.questions.ElRemitenteDelPaquete;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class PaquetesStepDefinitions {

    @When("consulta el paquete con código {string}")
    public void consultarPaquete(String codigo) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ConsultarPaquetePorCodigo.conCodigo(codigo)
        );
    }

    @Then("debería ver que el remitente es {string}")
    public void validarRemitente(String remitenteEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ElRemitenteDelPaquete.es(), equalTo(remitenteEsperado))
        );
    }
}
