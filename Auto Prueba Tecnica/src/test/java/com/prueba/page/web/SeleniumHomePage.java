package com.prueba.page.web;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class SeleniumHomePage extends PageObject {

    public static final String URL = "https://selenium.dev";

    public static final Target MENU_DOCUMENTATION = Target.the("menú Documentation")
            .locatedBy("//span[normalize-space()='Documentation']");

    public static final Target BOTON_BUSQUEDA = Target.the("placeholder de búsqueda")
            .locatedBy("//span[@class='DocSearch-Button-Placeholder']");


    public static final Target INPUT_BUSQUEDA = Target.the("input de búsqueda")
            .locatedBy("//input[contains(@class,'DocSearch-Input')]");

    public static final Target RESULTADO_GRID = Target.the("resultado Grid")
            .locatedBy("//a[.//span[normalize-space()='Grid']]");
}


