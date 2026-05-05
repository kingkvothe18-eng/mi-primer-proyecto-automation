Feature: Login en SauceDemo

  Scenario: Login exitoso con credenciales válidas
    Given el usuario está en la página de login
    When ingresa el usuario "standard_user" y password "secret_sauce"
    Then debe ver la página de productos

  Scenario: Login fallido con password incorrecto
    Given el usuario está en la página de login
    When ingresa el usuario "standard_user" y password "password_mal"
    Then debe ver el mensaje de error "Epic sadface: Username and password do not match any user in this service"

  Scenario: Login con campos vacíos
    Given el usuario está en la página de login
    When ingresa el usuario "" y password ""
    Then debe ver el mensaje de error "Epic sadface: Username is required"

  Scenario Outline: Login con múltiples usuarios válidos
    Given el usuario está en la página de login
    When ingresa el usuario "<usuario>" y password "<password>"
    Then debe ver la página de productos

    Examples:
      | usuario                | password     |
      | standard_user          | secret_sauce |
      | performance_glitch_user| secret_sauce |
      | problem_user           | secret_sauce |