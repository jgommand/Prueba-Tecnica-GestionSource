package com.prueba.tasks.api;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Post;

public class RegisterUser implements Task {

    public static RegisterUser withData(String email, String password) {
        return Tasks.instrumented(RegisterUser.class, email, password);
    }

    private String email;
    private String password;

    public RegisterUser(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to("/api/register")
                        .with(request -> request
                                .header("x-api-key", "reqres_36ffeedef64f4c04b0fa8a785160465a")
                                .contentType("application/json")
                                .body("{\"email\": \"eve.holt@reqres.in\", \"password\": \"pistol\"}")
                        )
        );
    }
}