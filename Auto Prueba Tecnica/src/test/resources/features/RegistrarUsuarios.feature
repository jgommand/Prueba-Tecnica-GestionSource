Feature: Registro de usuario
  @Register
  Scenario: Registrar usuario correctamente
    Given que el usuario consulta la API
    When registro un usuario con email "eve.holt@reqres.in" y password "pistol"
    Then el registro es exitoso con status 200