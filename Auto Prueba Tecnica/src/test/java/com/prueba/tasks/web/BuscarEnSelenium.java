package com.prueba.tasks.web;

import com.prueba.page.web.SeleniumHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.openqa.selenium.Keys.ENTER;

public class BuscarEnSelenium implements Task {

    private final String texto;

    public BuscarEnSelenium(String texto) {
        this.texto = texto;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(SeleniumHomePage.BOTON_BUSQUEDA),
                WaitUntil.the(SeleniumHomePage.INPUT_BUSQUEDA, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(texto).into(SeleniumHomePage.INPUT_BUSQUEDA),
                WaitUntil.the(SeleniumHomePage.RESULTADO_GRID, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(SeleniumHomePage.RESULTADO_GRID)
        );
    }

    public static BuscarEnSelenium por(String texto) {
        return Tasks.instrumented(BuscarEnSelenium.class, texto);
    }
}