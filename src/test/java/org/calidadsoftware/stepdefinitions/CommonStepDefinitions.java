package org.calidadsoftware.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.Cast;

import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.thucydides.core.environment.SystemEnvironmentVariables;


public class CommonStepDefinitions {

    @Given("que el actor quiere verificar el API")
    @Given("que el actor quiere verificar el API de paquetes")
    public void prepararActor() {
        // Leer la URL desde serenity.properties
        String baseUrl = EnvironmentSpecificConfiguration
                .from(SystemEnvironmentVariables.createEnvironmentVariables())
                .getProperty("api.base.url");

        OnStage.setTheStage(Cast.ofStandardActors());
        OnStage.theActorCalled("Tester")
                .whoCan(CallAnApi.at(baseUrl));
    }
}
