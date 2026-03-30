package com.prueba.tasks.api;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class UpdateUser implements Task {

    public static UpdateUser withData() {
        return Tasks.instrumented(UpdateUser.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Put.to("/api/users/2")
                        .with(request -> request
                                .header("x-api-key", "reqres_36ffeedef64f4c04b0fa8a785160465a")
                                .contentType("application/json")
                                .body("{\"name\": \"morpheus\", \"job\": \"zion resident\"}")
                        )
        );
    }
}