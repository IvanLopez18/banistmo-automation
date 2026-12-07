package com.banistmo.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.text.PDFTextStripper;

import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentoProhibiciones implements Question<Boolean> {

    public static DocumentoProhibiciones esValido() {
        return new DocumentoProhibiciones();
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        Path archivo = Path.of(
                "target", "descargas", "Prohibiciones.pdf"
        );

        try {
            if (!Files.exists(archivo) || Files.size(archivo) == 0) {
                return false;
            }

            try (var documento = Loader.loadPDF(archivo.toFile())) {

                if (documento.getNumberOfPages() != 3) {
                    return false;
                }

                String contenido = new PDFTextStripper()
                        .getText(documento)
                        .toLowerCase();

                return contenido.contains("prohibiciones")
                        && contenido.contains("operaciones pasivas")
                        && contenido.contains("operaciones activas")
                        && contenido.contains("operaciones neutras");
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "No fue posible consultar el documento Prohibiciones", e
            );
        }
    }
}
