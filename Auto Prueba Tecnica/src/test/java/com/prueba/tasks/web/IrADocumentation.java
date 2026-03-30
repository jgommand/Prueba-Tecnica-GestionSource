package com.prueba.tasks.web;

import com.prueba.page.web.SeleniumHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.Tasks;

public class IrADocumentation implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(SeleniumHomePage.MENU_DOCUMENTATION)
        );
    }

    public static IrADocumentation pagina() {
        return Tasks.instrumented(IrADocumentation.class);
    }
}