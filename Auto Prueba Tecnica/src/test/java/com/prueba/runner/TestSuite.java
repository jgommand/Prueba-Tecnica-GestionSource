package com.prueba.runner;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import io.cucumber.junit.CucumberOptions;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.prueba.stepdefinitions",
        tags = "@Register",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class TestSuite {
}