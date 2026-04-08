# Java UI Tests

Suite de automatizacion UI en Java para el sitio `cotizador`.

## Requisitos

- Java 17
- Maven 3.9+
- Google Chrome instalado
- La aplicacion web levantada y accesible por URL

## Ejecucion rapida

Desde `/Users/user/Documents/2026/nArca/java-ui-tests`:

```bash
mvn test -Dheadless=true
```

Si quieres ver el navegador:

```bash
mvn test -Dheadless=false
```

## Ejecutar una clase especifica

```bash
mvn -Dtest=PlanSelectionTests test
mvn -Dtest=IdentificationValidationTests test
mvn -Dtest=RecurringFlowUiTests test
```

## Ejecutar un metodo especifico

```bash
mvn -Dtest=RecurringFlowUiTests#shouldOpenMonthlyPurchaseFlow test
```

## Variables soportadas

- `baseUrl`: URL base del sitio. Por defecto `https://asistencias.addiuva.ec/#`
- `headless`: `true` o `false`
- `browser`: por ahora `chrome`
- `timeoutSeconds`: tiempo maximo de espera por defecto. Ejemplo `20`

## Alcance de la suite

- Seleccion de planes
- Validaciones frontend de identificacion
- Flujo UI de cotizacion
- Flujo UI mensual y anual hasta la pantalla de datos de facturacion

No ejecuta el pago real ni valida gateway.
