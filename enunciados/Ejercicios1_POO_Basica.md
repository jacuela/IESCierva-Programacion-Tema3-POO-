# Tema 3 - POO
# Relación de ejercicios 1

## Ejercicio01 - Persona
Crea una clase `Persona` con los atributos privados `nombre`, `dni`, `fechaNacimiento` (de tipo `LocalDate`), `sexo` (un enumerado `Sexo` con los valores `MASCULINO` y `FEMENINO`) y `edad`. El constructor recibirá el nombre, la fecha de nacimiento y el sexo; el DNI se asignará después mediante `setDni()`, que solo lo aceptará si está formado por 8 dígitos seguidos de una letra (en caso contrario mostrará un mensaje de error y no lo asignará). La edad tampoco se recibe en el constructor: se obtiene mediante un método privado `calcularEdad()` a partir de la fecha de nacimiento, y debe actualizarse si esta cambia. La clase tendrá getters para todos los atributos, setters para todos salvo la edad, y un método `imprimir()` que muestre por pantalla los datos de la persona. Por último, crea una clase `Main` que cree varias personas, les asigne el DNI (probando alguno incorrecto), modifique algún dato y las imprima.


## Ejercicio02 - Cubo de agua
Crear una clase cubo para implementar un cubo que se puede rellenar con litros de agua. La clase tendrá dos atributos (capacidadMax y contenido).

El atributo capacidadMax no se podrá modificar una vez creado el objeto.

Dispondrá de métodos para llenar el cubo, para vaciar el cubo, y para rellenar el cubo añadiendo la cantidad de litros que queramos, pero sin desbordarlo. También implementaremos un método para pintar el cubo.


PROGRAMA PRINCIPAL (Inicio.java)
1. Crear un cubo de 5 litros y pintarlo.
2. Rellenar el cubo con 4 litros y pintarlo.
3. Rellenar el cubo con 2 litros —> DEBE DAR ERROR DE DESBORDE
4. Volver a pintar el cubo y comprobar que no se han añadido los 2 litros
5. Vaciar el cubo y pintarlo

<img src="img/ejer01_cubo.png" width="200">

![ejer01_cubo2.png](img/ejer01_cubo2.png)



## Ejercicio03 - Bicicleta (ejercicio raro, es prescindible)
Una bicicleta marca ACME tiene un plato y 5 piñones. Implementa la clase Bicicleta, con los siguientes atributos y métodos:
- revoluciones: de tipo entero     //velocidad de las pedaladas
- piñonActual: de tipo entero
- pedalear(): dobla las revoluciones (si esta parada se pone a 1 km/h).
- frenar(): reduce a la mitad las revoluciones
- cambiarPiñon(int piñon): ajusta el piñón al dado.
- mostrarVelocidad(): muestra por consola la velocidad. Hay que calcularla (revoluciones x multiplicador piñón).

Constructor: Por defecto, la bici arranca en el piñón 3 y está parada (con 0 revoluciones).

En el programa principal:
1. Crea dos objetos de la clase bicicleta: miBicicleta y tuBicicleta
2. Pedalea dos veces con miBici y cambia al piñón 2.
3. Pedalea tres veces con tuBici y cambia al piñón 6.
4. Pedalea tres veces con tuBici y cambia al piñón 5.
5. Muestra ambas velocidades

|Piñon|Multiplicador|
|--------|----------|
|5|x0.3|
|4|x0.5|
|3|x1|
|2|x1.5|
|1|x2|

### MODIFICACIÓN1:
Haz que la bici tenga un propietario. Este se inicializa en el constructor y no puede cambiar. Al mostrar la velocidad de la bici, se muestra el propietario.


