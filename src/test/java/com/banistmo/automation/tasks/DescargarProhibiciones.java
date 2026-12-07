package com.banistmo.automation.tasks;

import com.banistmo.automation.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import static org.assertj.core.api.Assertions.assertThat;

public class DescargarProhibiciones implements Task {

    public static DescargarProhibiciones ahora() {
        return Tasks.instrumented(DescargarProhibiciones.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        var enlace = BanistmoPage.ENLACE_PROHIBICIONES.resolveFor(actor);

        String url = enlace.getAttribute("href");

        if (url.startsWith("//")) {
            url = "https:" + url;
        }

        try {
            Path carpeta = Path.of("target", "descargas");
            Files.createDirectories(carpeta);

            Path archivo = carpeta.resolve("Prohibiciones.pdf");

            HttpClient cliente = HttpClient.newHttpClient();

            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<Path> respuesta = cliente.send(
                    solicitud,
                    HttpResponse.BodyHandlers.ofFile(
                            archivo,
                            StandardOpenOption.CREATE,
                            StandardOpenOption.WRITE,
                            StandardOpenOption.TRUNCATE_EXISTING
                    )
            );

            assertThat(respuesta.statusCode()).isEqualTo(200);
            assertThat(archivo).exists();
            assertThat(Files.size(archivo)).isGreaterThan(0);

        } catch (Exception e) {
            throw new RuntimeException("Error al descargar el documento Prohibiciones", e);
        }
    }
}
