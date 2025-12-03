package org.calidadsoftware.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.rest.SerenityRest;

public class ElRemitenteDelPaquete implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        // Como la respuesta es un objeto JSON, accedemos directo al campo
        return SerenityRest.lastResponse().jsonPath().getString("remitente");
    }

    public static ElRemitenteDelPaquete es() {
        return new ElRemitenteDelPaquete();
    }
}
