@WEB
Feature: Pruebas web en selenium.dev

  @Prueba1
  Scenario: Validar que la página principal carga correctamente
    Given que el usuario navega a selenium.dev
    Then la página principal muestra el título esperado

  @Prueba2
  Scenario: Verificar navegación a Documentation
    Given que el usuario navega a selenium.dev
    When el usuario ingresa al apartado Documentation
    Then la página Documentation carga correctamente

  @Prueba3
  Scenario: Validar búsqueda en el sitio
    Given que el usuario navega a selenium.dev
    When el usuario busca "grid"
    Then los resultados corresponden a la búsqueda "grid"