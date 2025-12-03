package org.calidadsoftware.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ConsultarPaquetePorCodigo implements Task {

    private final String codigo;

    public ConsultarPaquetePorCodigo(String codigo) {
        this.codigo = codigo;
    }

    public static ConsultarPaquetePorCodigo conCodigo(String codigo) {
        return instrumented(ConsultarPaquetePorCodigo.class, codigo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                //  ahora usamos la URL correcta
                Get.resource("/api/paquetes/" + codigo)
        );
    }
}
