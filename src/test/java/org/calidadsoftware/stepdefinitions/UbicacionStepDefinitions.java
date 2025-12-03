package org.calidadsoftware.stepdefinitions;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;
import org.calidadsoftware.tasks.ConsultarUltimaUbicacion;
import org.calidadsoftware.questions.LaUbicacionDelPaquete;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class UbicacionStepDefinitions {

    @When("consulta la última ubicación del paquete con código {string}")
    public void consultarUltimaUbicacion(String codigo) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ConsultarUltimaUbicacion.delPaquete(codigo)
        );
    }

    @Then("debería ver que la ubicación es {string}")
    public void validarUbicacion(String ubicacionEsperada) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(LaUbicacionDelPaquete.es(), equalTo(ubicacionEsperada))
        );
    }
}
