package org.calidadsoftware.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import org.calidadsoftware.tasks.ConsultarPing;
import org.calidadsoftware.questions.ElCodigoDeRespuesta;
import org.calidadsoftware.questions.ElMensajeDelPing;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class PingStepDefinitions {

    @When("consulta el endpoint de ping")
    public void consultarPing() {
        OnStage.theActorInTheSpotlight().attemptsTo(ConsultarPing.delApi());
    }

    @Then("debería ver que el código de respuesta es {int}")
    public void validarCodigo(int codigo) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ElCodigoDeRespuesta.es(), equalTo(codigo))
        );
    }

    @Then("el mensaje es {string}")
    public void validarMensaje(String mensaje) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ElMensajeDelPing.es(), equalTo(mensaje))
        );
    }
}
