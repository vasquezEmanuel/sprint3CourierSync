Feature: Verificar el estado del API de Inventario

  Scenario: Consultar el endpoint /ping
    Given que el actor quiere verificar el API
    When consulta el endpoint de ping
    Then debería ver que el código de respuesta es 200
    And el mensaje es "✅ Inventario API funcionando correctamente!"
