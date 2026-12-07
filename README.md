# Banistmo Automation

Automatización de pruebas web para el portal de **Banistmo**, desarrollada como parte de un ejercicio técnico de QA Automation.

El proyecto utiliza Serenity BDD, Selenium WebDriver, Cucumber y el patrón Screenplay para automatizar la consulta y descarga del documento de prohibiciones asociado a los préstamos de automóviles.

## Objetivo de la automatización

Validar el siguiente flujo funcional:

1. Ingresar al portal de [Banistmo](https://www.banistmo.com/personas/).
2. Cerrar el aviso de privacidad y el modal promocional.
3. Navegar a **Productos & servicios → Préstamos de autos**.
4. Seleccionar **Préstamos de Automóviles Regulares**.
5. Ingresar a la sección **Tasas y tarifas**.
6. Descargar el documento **Prohibiciones.pdf**.
7. Validar que el documento descargado exista, tenga contenido, contenga tres páginas y presente las secciones esperadas:
    - Prohibiciones.
    - Operaciones pasivas.
    - Operaciones activas.
    - Operaciones neutras.

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje de programación |
| Gradle 8.10 | Gestión y ejecución del proyecto |
| Serenity BDD 5.4.2 | Framework de automatización y reportes |
| Selenium WebDriver | Automatización del navegador |
| Cucumber 8.0.4 | Especificación de escenarios BDD |
| JUnit 6.1.3 | Ejecución de pruebas |
| Screenplay | Patrón de diseño de automatización |
| Apache PDFBox 3.0.5 | Lectura y validación de documentos PDF |
| AssertJ | Validaciones y aserciones |

## Arquitectura del proyecto

Se utiliza el patrón Screenplay para separar las responsabilidades de la automatización.

```text
src
└── test
    ├── java
    │   └── com.banistmo.automation
    │       ├── questions
    │       │   └── DocumentoProhibiciones.java
    │       ├── runners
    │       │   └── RunCucumberTest.java
    │       ├── stepdefinitions
    │       │   └── BanistmoStepDefinitions.java
    │       ├── tasks
    │       │   ├── SeleccionarPrestamoRegular.java
    │       │   └── DescargarProhibiciones.java
    │       └── userinterfaces
    │           └── BanistmoPage.java
    └── resources
        ├── features
        │   └── banistmo.feature
        └── serenity.conf
```

### Responsabilidades

- **Runners:** configuración y ejecución de los escenarios.
- **Step Definitions:** conexión entre los pasos de Gherkin y las interacciones de Screenplay.
- **Tasks:** ejecución de acciones de navegación y descarga.
- **Questions:** consulta y validación del documento descargado.
- **User Interfaces:** centralización de los localizadores de la página.

## Requisitos previos

Antes de ejecutar el proyecto se requiere:

- JDK 21.
- Git.
- Conexión a internet.
- Navegador Google Chrome.

El proyecto incluye Gradle Wrapper, por lo que no es necesario instalar Gradle globalmente.

## Ejecución del proyecto

Clonar el repositorio:

```bash
git clone https://github.com/IvanLopez18/banistmo-automation.git
```

Ingresar al directorio:

```bash
cd banistmo-automation
```

Ejecutar las pruebas:

**Windows (PowerShell):**

```powershell
.\gradlew.bat clean test
```

**Linux / macOS:**

```bash
./gradlew clean test
```

## Resultado de las pruebas

Al finalizar la ejecución:

- El documento descargado se almacena en `target/descargas/Prohibiciones.pdf`.
- Serenity genera los reportes de ejecución en:

```text
target/site/serenity/index.html
```

Para consultar el reporte, abre `index.html` en un navegador.

## Autor

**QA Automation Engineer**

Proyecto desarrollado con Java, Serenity BDD, Selenium WebDriver, Cucumber y Screenplay.

Repositorio: https://github.com/IvanLopez18/banistmo-automation