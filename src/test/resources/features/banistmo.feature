Feature: Consulta de prohibiciones en Banistmo

  @smoke
  Scenario: Descargar el documento de prohibiciones de préstamos de automóviles
    Given que ingreso al portal de Banistmo
    When navego hasta los prestamos de automoviles regulares
    And ingreso a la seccion de tasas y tarifas
    Then debo poder descargar el documento de prohibiciones
    And el documento descargado debe contener informacion valida