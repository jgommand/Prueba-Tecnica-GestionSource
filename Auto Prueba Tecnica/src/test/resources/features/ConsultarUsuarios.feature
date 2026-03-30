Feature: Obtener usuarios
  @Consultar
  Scenario: Consultar usuarios
    Given que el usuario consulta la API
    When consulto la lista de usuarios
    Then el status code debe ser 200