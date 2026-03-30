package com.prueba.tasks.api;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Get;

public class GetUsers implements Task {

    public static GetUsers list() {
        return Tasks.instrumented(GetUsers.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/api/users")
                        .with(request -> request
                                .header("x-api-key", "reqres_36ffeedef64f4c04b0fa8a785160465a"))
        );
    }
}