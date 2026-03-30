package com.prueba.tasks.web;

import com.prueba.page.web.SeleniumHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirSeleniumWeb implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(SeleniumHomePage.URL)
        );
    }

    public static AbrirSeleniumWeb pagina() {
        return instrumented(AbrirSeleniumWeb.class);
    }
}