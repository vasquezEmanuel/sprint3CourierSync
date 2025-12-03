Feature: Consultar última ubicación de un paquete

  Scenario: Consulta de última ubicación por código
    Given que el actor quiere verificar el API de paquetes
    When consulta la última ubicación del paquete con código "PKG-002-B"
    Then debería ver que la ubicación es "centro-distribucion, antioquia, el-bagre"
