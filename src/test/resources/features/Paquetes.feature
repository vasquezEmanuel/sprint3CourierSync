Feature: Consultar paquetes por código

  Scenario: Consulta por código válido
    Given que el actor quiere verificar el API de paquetes
    When consulta el paquete con código "PKG-002-B"
    Then debería ver que el remitente es "Carlos Ruiz"
