package com.banistmo.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BanistmoPage {

    private BanistmoPage() {
    }

    public static final Target CERRAR_MODAL_PROMOCIONAL =
            Target.the("Botón cerrar modal promocional")
                    .located(By.cssSelector(
                            "button[data-testid='or-promotional-modal__close']"
                    ));

    public static final Target MENU_PRODUCTOS_SERVICIOS =
            Target.the("Menú Productos y servicios")
                    .located(By.cssSelector(
                            "button[aria-label='Abrir menú de navegación']"
                    ));

    public static final Target ENLACE_PRESTAMOS_AUTOS =
            Target.the("Enlace Préstamos de autos")
                    .located(By.cssSelector(
                            "a[href='/personas/prestamos/auto']"
                    ));

    public static final Target TARJETA_PRESTAMOS_REGULARES =
            Target.the("Tarjeta de préstamos de automóviles regulares")
                    .located(By.xpath(
                            "//div[@data-testid='ml-card']" +
                                    "[.//h3[normalize-space()='Préstamos de Automóviles Regulares']]"
                    ));

    public static final Target BOTON_DESCUBRE_MAS =
            Target.the("Botón Descubre más de préstamos regulares")
                    .located(By.xpath(
                            "//div[@data-testid='ml-card']" +
                                    "[.//h3[normalize-space()='Préstamos de Automóviles Regulares']]" +
                                    "//button[@data-testid='ml-card-actions-button']"
                    ));

    public static final Target ENLACE_PROHIBICIONES =
            Target.the("Enlace de descarga Prohibiciones")
                    .located(By.cssSelector(
                            "a[data-testid='at-link'][aria-label='Prohibiciones']"
                    ));

    public static final Target AVISO_PRIVACIDAD =
            Target.the("Botón Entendido del aviso de privacidad")
                    .located(By.xpath("//button[normalize-space()='Entendido']"));

    public static final Target PESTANA_TASAS_TARIFAS =
            Target.the("Pestaña Tasas y tarifas")
                    .located(By.cssSelector(
                            "li[data-testid='_mlTabItem-Personas > Préstamos > Auto / Crédito Ágil > Tabs > Tasas y tarifas']"
                    ));
}
