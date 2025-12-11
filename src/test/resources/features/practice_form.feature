Feature: Registro en formulario de práctica
  Como usuario del sistema
  Quiero completar el formulario de registro
  Para validar el funcionamiento del formulario en diferentes escenarios

  Scenario: Registro exitoso con campos obligatorios
    Given que el usuario abre el formulario de registro
    When completa los campos obligatorios:
      | firstName | Juan        |
      | lastName  | Pérez       |
      | gender    | Male        |
      | mobile    | 1234567890  |
    And envía el formulario
    Then debería visualizar un mensaje o modal de registro exitoso

  Scenario: Registro con campos adicionales
    Given que el usuario abre el formulario de registro
    When completa los campos obligatorios:
      | firstName | María       |
      | lastName  | López       |
      | gender    | Female      |
      | mobile    | 0987654321  |
    And completa los campos adicionales:
      | email           | maria@test.com        |
      | hobbies         | Reading               |
      | currentAddress  | Calle 123 - Lima      |
    And envía el formulario
    Then debería visualizar un mensaje o modal de registro exitoso

  Scenario: Validación de formulario incompleto
    Given que el usuario abre el formulario de registro
    When intenta enviar el formulario sin llenar los campos obligatorios
    Then el formulario no debe enviarse correctamente
