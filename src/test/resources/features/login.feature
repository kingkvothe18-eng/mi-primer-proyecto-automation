Feature: Login en SauceDemo

  Scenario: Login exitoso con credenciales válidas
    Given el usuario está en la página de login
    When ingresa el usuario "standard_user" y password "secret_sauce"
    Then debe ver la página de productos