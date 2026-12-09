# Tema 3 - POO
# Relación de ejercicio 1

## Ejercicio01 - Bicicleta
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

### MODIFICACIÓN1:
Haz que la bici tenga un propietario. Este se inicializa en el constructor y no puede cambiar. Al mostrar la velocidad de la bici, se muestra el propietario.

### MODIFICACIÓN2:
Crea un método llamado obtenerVelocidad() que me devuelva la velocidad de la bici (en lugar de imprimirla directamente como hace el otro método).

6. Muestra ambas velocidades (incluido el propietario) usando este método.

Observa la diferencia de uso en el main() del método mostrarVelocidad() y el método obtenerVelocidad(). Aunque ambos sirven para saber la velocidad, el uso del método es distinto.


|Piñon|Multiplicador|
|--------|----------|
|5|x0.3|
|4|x0.5|
|3|x1|
|2|x1.5|
|1|x2|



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