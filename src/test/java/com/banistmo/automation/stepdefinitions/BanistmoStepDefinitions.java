package com.banistmo.automation.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import com.banistmo.automation.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import com.banistmo.automation.tasks.SeleccionarPrestamoRegular;
import com.banistmo.automation.tasks.DescargarProhibiciones;
import com.banistmo.automation.questions.DocumentoProhibiciones;
import static org.assertj.core.api.Assertions.assertThat;


public class BanistmoStepDefinitions {

    private Actor usuario;

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
        usuario = OnStage.theActorCalled("Usuario");
    }

    @Given("que ingreso al portal de Banistmo")
    public void ingresarAlPortal() {

        usuario.attemptsTo(
                Open.url("https://www.banistmo.com/personas/")
        );

        // Maximizar ventana de Chrome
        BrowseTheWeb.as(usuario)
                .getDriver()
                .manage()
                .window()
                .maximize();

        usuario.attemptsTo(
                WaitUntil.the(BanistmoPage.AVISO_PRIVACIDAD, isClickable())
                        .forNoMoreThan(15).seconds(),

                Click.on(BanistmoPage.AVISO_PRIVACIDAD),

                WaitUntil.the(
                        BanistmoPage.CERRAR_MODAL_PROMOCIONAL,
                        isClickable()
                ).forNoMoreThan(15).seconds(),

                Click.on(BanistmoPage.CERRAR_MODAL_PROMOCIONAL),

                WaitUntil.the(
                        BanistmoPage.MENU_PRODUCTOS_SERVICIOS,
                        isClickable()
                ).forNoMoreThan(15).seconds(),

                Click.on(BanistmoPage.MENU_PRODUCTOS_SERVICIOS),

                WaitUntil.the(
                        BanistmoPage.ENLACE_PRESTAMOS_AUTOS,
                        isClickable()
                ).forNoMoreThan(15).seconds(),

                Click.on(BanistmoPage.ENLACE_PRESTAMOS_AUTOS)
        );
    }

    @When("navego hasta los prestamos de automoviles regulares")
    public void navegarPrestamosAutomoviles() {
        usuario.attemptsTo(
                SeleccionarPrestamoRegular.ahora()
        );
    }

    @When("ingreso a la seccion de tasas y tarifas")
    public void ingresarTasasYTarifas() {

        usuario.attemptsTo(
                WaitUntil.the(BanistmoPage.PESTANA_TASAS_TARIFAS, isVisible())
                        .forNoMoreThan(15).seconds(),

                Scroll.to(BanistmoPage.PESTANA_TASAS_TARIFAS),

                WaitUntil.the(BanistmoPage.PESTANA_TASAS_TARIFAS, isClickable())
                        .forNoMoreThan(10).seconds(),

                Click.on(BanistmoPage.PESTANA_TASAS_TARIFAS)
        );
    }

    @Then("debo poder descargar el documento de prohibiciones")
    public void descargarProhibiciones() {
        usuario.attemptsTo(
                DescargarProhibiciones.ahora()
        );
    }

    @Then("el documento descargado debe contener informacion valida")
    public void validarDocumento() {
        assertThat(usuario.asksFor(DocumentoProhibiciones.esValido()))
                .isTrue();
    }
}
