package com.banistmo.automation.tasks;

import com.banistmo.automation.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarPrestamoRegular implements Task {

    public static Performable ahora() {
        return Tasks.instrumented(SeleccionarPrestamoRegular.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(
                        BanistmoPage.TARJETA_PRESTAMOS_REGULARES,
                        isVisible()
                ).forNoMoreThan(15).seconds()
        );

        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        WebElement boton = BanistmoPage.BOTON_DESCUBRE_MAS
                .resolveFor(actor);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior:'instant', block:'center'});",
                boton
        );

        actor.attemptsTo(
                WaitUntil.the(
                        BanistmoPage.BOTON_DESCUBRE_MAS,
                        isClickable()
                ).forNoMoreThan(10).seconds(),

                Click.on(BanistmoPage.BOTON_DESCUBRE_MAS)
        );
    }
}
