Feature: Ingresar al sistema con credenciales válidas

  Scenario: Ingresar al sistema
    Given Que el usuario esta en el Home Page
    When  Verificar que el usuario este en el Home Page
    Then  El usuario ingresa el correo electronico
    And El usuario ingresa al modulo PIM
    And El usurio hace clic en ingresar empleado
    And El usurio ingresa el nombre completo y id del empleado
    And El usurio guarda el formulario con los datos
    
    
