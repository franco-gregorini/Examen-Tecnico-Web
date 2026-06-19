# language: es
Característica: Flujo de login en AutomationExercise

  Antecedentes:
    Dado que abro el sitio

  Escenario: Login exitoso
    Dado que tengo un usuario registrado
    Cuando voy a la pagina de login
    Y inicio sesion con las credenciales del usuario registrado
    Entonces deberia ver indicador de sesion iniciada

  Escenario: Login con credenciales invalidas
    Cuando voy a la pagina de login
    Y inicio sesion con email "wrong@example.com" y password "wrongpass"
    Entonces deberia ver un error de autenticacion

  Escenario: Login con campos vacios
    Cuando voy a la pagina de login
    Y inicio sesion con email "" y password ""
    Entonces deberia ver un error de autenticacion


