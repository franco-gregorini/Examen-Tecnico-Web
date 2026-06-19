# language: es
Característica: Flujo de registro en AutomationExercise

  Antecedentes:
    Dado que abro el sitio

  Escenario: Registro exitoso de usuario
    Cuando voy a la pagina de registro
    Y registro un nuevo usuario
    Entonces deberia ver confirmacion de cuenta creada
