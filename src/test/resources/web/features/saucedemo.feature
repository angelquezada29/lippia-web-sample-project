Feature: Ingresar al sitio web de saucedemo y realizar compras

  @Login
  Scenario: El cliente inicia sesion con las credenciales validas
    Given El cliente esta en la pagina de saucedemo
    When El cliente ingresa las credenciales validas
    Then El cliente verifica que inicio sesion correctamente