# Examen-Tecnico-Web

Proyecto de automatizacion web realizado con Selenium y Cucumber para validar flujos de login y registro en Automation Exercise.

## Tecnologias usadas

1. Java 21
2. Maven
3. Selenium WebDriver
4. Cucumber (BDD)
5. WebDriverManager

## Requisitos previos

1. Tener instalado Java 21.
2. Tener instalado Maven 3.9 o superior.
3. Tener Google Chrome instalado.
4. Tener conexion a internet (las pruebas usan un sitio web publico).

## Instalacion

1. Clonar el repositorio:

```bash
git clone <URL_DEL_REPOSITORIO>
```

2. Entrar al proyecto:

```bash
cd Examen-Tecnico-Web
```

3. Verificar herramientas instaladas:

```bash
java -version
mvn -version
```

## Ejecucion de pruebas

Para ejecutar todos los escenarios:

```bash
mvn test
```

## Ejecutar viendo el navegador

Por defecto el proyecto corre en modo headless. Para ver Chrome durante la ejecucion:

```bash
mvn test -DshowBrowser=true
```

## Escenarios automatizados

1. Login exitoso.
2. Login con credenciales invalidas.
3. Login con campos vacios.
4. Registro exitoso de usuario.

## Reportes

Despues de ejecutar, Cucumber genera reportes en:

1. target/cucumber-reports/cucumber.html
2. target/cucumber-reports/cucumber.json
3. target/cucumber-reports/cucumber.xml

Para abrir el reporte HTML en Windows (PowerShell):

```powershell
start target\cucumber-reports\cucumber.html
```

## Estructura principal del proyecto

1. src/test/resources/features
2. src/test/java/com/culqui/web/RunCucumberTest.java
3. src/test/java/com/culqui/web/steps/Hooks.java
4. src/test/java/com/culqui/web/steps/LoginSteps.java
5. src/test/java/com/culqui/web/steps/RegistroSteps.java

## Notas

1. Los usuarios para registro se generan con correo unico usando timestamp.
2. Si una prueba falla por internet lento, volver a ejecutar mvn test.
