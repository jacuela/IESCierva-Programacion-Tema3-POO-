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


## Ejercicio04 - Clase Libro
Crear una clase para manejar libros. Un libro tiene isbn, título, autor y año. A la hora de crear un libro, lo podemos hacer de dos formas: indicando [título, autor, año] o indicando [ISBN, título, autor, año].

El ISBN tendra el formato de LLDDD (siendo L una letra y D un dígito).

**Metodos**
- Implementar getters and setters. Si no tiene ISBN, te devolverá la frase `*** TITULO no tiene ISBN ***`. 
- Un método llamado `citaBibliografica` que **te devuelva** la cita bibliográfica del libro con el formato `Apellido, N. (Año). Título del libro. (ISBN).` o `Apellido, N. (Año). Título del libro. (sin isbn).` en caso de no tener el isbn. 

También, un método para comprobar que un ISBN tiene el formato correcto. Puedes llamarlo `checkISBN`

### PROGRAMA PRINCIPAL

**Parte1**
Crear los siguientes tres libros:
- libro1 --> El hobbit, de John Ronald Reuel Tolkien, del año 1937. Sin ISBN.
- libro2 --> Moby Dick, de Herman Melvill, del año 1851. El isbn es LX123
- libro3 --> Momo, de Michael Ende, del año 1973. Sin ISBN

Luego:
- Añadir el ISBN FW002 al primer libro
- Mostrar la cita bibliográfica de los tres libros.
- Obtener el ISBN de `libro3`
- Añade la línea `libro1 = libro2`.
- De nuevo, mostrar la cita bibliográfica de los tres libros. ¿qué consecuencias tiene la instrucción anterior?

**Parte2**
- Define un array para guardar libros. PROBLEMA: ¿de qué tamaño?. Vale, ponle tamaño 10.
- Crea los tres libros anteriores y mételos en el array.
- Recorre el array e imprime la cita bibliográfica de ellos.
- Muestra el título de los libros que empiecen por la letra 'M'.

**Parte3**
Mismo que la parte2, pero usando la clase `ArrayList`.


## Ejercicio05 - Clase Casa
Crear la clase Casa para guardar datos sobre casas de una inmobiliaria. Las casas tienen un propietario, pueden ser de una y dos plantas y tienen un precio de venta. Todos los datos se deben conocer al crear una nueva casa.

![ejer05.png](img/ejer05.png)

Definir un método privado que calcule la superficie total, sumando los metros de las dos plantas.

El método público imprimirDatos( ) mostrará los datos de la casa (propietario, superficie total y precio).  Usar el método privado para obtener la superficie total.

### PROGRAMA PRINCIPAL
Crear el menú siguiente y probar sus opciones. Usa un ArrayList para guardar las casas.

![ejercicio05_2.png](img/ejercicio05_2.png)

Crear las siguientes tres casas:
- CASA1 - Juan - 100m - 50m - 250.000€
- CASA2 - Pedro - 120m - 150.000€
- CASA3 - Alicia - 70m - 70m - 200.000€
