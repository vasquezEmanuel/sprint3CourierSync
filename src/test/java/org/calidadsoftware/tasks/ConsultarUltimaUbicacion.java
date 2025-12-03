package org.calidadsoftware.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ConsultarUltimaUbicacion implements Task {

    private final String codigo;

    public ConsultarUltimaUbicacion(String codigo) {
        this.codigo = codigo;
    }

    public static ConsultarUltimaUbicacion delPaquete(String codigo) {
        return instrumented(ConsultarUltimaUbicacion.class, codigo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/api/paquetes/" + codigo + "/ubicaciones/ultima")
        );
    }
}
