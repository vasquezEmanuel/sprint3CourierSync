package org.calidadsoftware.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.rest.SerenityRest;

public class LaUbicacionDelPaquete implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        // La respuesta es un objeto JSON, accedemos directo al campo "ubicacion"
        return SerenityRest.lastResponse().jsonPath().getString("ubicacion");
    }

    public static LaUbicacionDelPaquete es() {
        return new LaUbicacionDelPaquete();
    }
}
