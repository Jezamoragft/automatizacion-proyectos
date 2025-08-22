Feature: Yo como usuario quiero hacer un registro exitoso en utest

  @RegistroWebFinal
  Scenario: registro en Utest
    Given Ingreso a la pagina utest
    When Completa el formulario
    Then Valido registro exitoso