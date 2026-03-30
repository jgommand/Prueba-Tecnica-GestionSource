Feature: Actualizar usuario
  @Actualizar
  Scenario: Actualizar datos de usuario correctamente
    Given que el usuario consulta la API
    When actualiza el usuario
    Then la actualizacion es exitosa con status 200