# Ejercicio 1 de POO: la clase `Persona`

Hasta ahora todos nuestros programas tenían un `main` y funciones `public static`. En este ejercicio vamos a crear nuestra **primera clase**: un "molde" que describe cómo es una persona, y a partir del cual crearemos **objetos** (personas concretas).

## Lo que vas a construir

Un proyecto con tres archivos:

| Archivo         | Qué contiene |
|-----------------|---|
| `TipoSexo.java` | Un enumerado con los valores `MASCULINO` y `FEMENINO` |
| `Persona.java`  | La clase `Persona` con sus atributos y métodos |
| `Main.java`     | Un `main` que crea varias personas y muestra sus datos |

Cada persona tendrá estos datos:

| Dato | Tipo        | Observaciones |
|---|-------------|---|
| nombre | `String`    | |
| fechaNacimiento | `LocalDate` | Clase de Java para fechas (`java.time.LocalDate`) |
| dni | `String`    | Ejemplo: `"12345678Z"` |
| sexo | `TipoSexo`  | El enumerado que crearás en el paso 1 |
| edad | `int`       | **Campo calculado**: nadie le da valor desde fuera, se calcula a partir de la fecha de nacimiento |



## Paso 1. El enumerado `TipoSexo`

Un **enumerado** (`enum`) es un tipo que solo puede tomar unos valores fijos. Así evitamos que alguien escriba `"masculino"`, `"Masc"`, `"H"`... cada uno a su manera.

Crea el archivo `TipoSexo.java`:

```java
public enum TipoSexo {
    MASCULINO,
    FEMENINO
}
```

Para usarlo se escribe el nombre del enum, un punto y el valor:

```java
TipoSexo s = TipoSexo.FEMENINO;
System.out.println(s);   // muestra FEMENINO
```


## Paso 2. Los atributos de la clase `Persona`

Crea el archivo `Persona.java` y declara los atributos. Los atributos son **privados** (`private`): desde fuera de la clase no se puede acceder a ellos directamente, solo a través de los métodos que nosotros decidamos ofrecer.

```java
import java.time.LocalDate;

public class Persona {

    private String nombre;
    private LocalDate fechaNacimiento;
    private String dni;
    private TipoSexo sexo;
    private int edad;   // campo calculado

    // aquí irán el constructor y los métodos
}
```

> **La edad es un campo calculado.** Es un atributo como los demás, pero **nunca se recibe desde fuera**: su valor lo calcula la propia clase a partir de `fechaNacimiento`, con un método privado que escribiremos en el paso 5. Así es imposible que alguien cree una persona nacida en 2008 con 50 años.



## Paso 3. El constructor

El **constructor** es un método especial que se ejecuta al crear un objeto con `new`. Se llama igual que la clase y no tiene tipo de retorno (ni siquiera `void`). Su trabajo es dar valor inicial a los atributos.

Añade dentro de la clase:

```java
public Persona(String nombre, LocalDate fechaNacimiento, TipoSexo sexo) {
    this.nombre = nombre;
    this.fechaNacimiento = fechaNacimiento;
    this.sexo = sexo;
    this.edad = calcularEdad();   // la edad no llega por parámetro: se calcula
}
```

Fíjate en que el constructor recibe **tres** parámetros:

- La **edad** no se pasa: se calcula con el método `calcularEdad()` (lo escribirás en el paso 5).
- El **DNI** tampoco se pasa: se lo daremos más tarde con `setDni(...)`. Mientras no se asigne, el atributo `dni` vale `null` (el valor por defecto de un `String` que no apunta a ningún texto).

`this.nombre` es el **atributo** del objeto; `nombre` (sin `this`) es el **parámetro** que recibe el constructor. Como se llaman igual, `this` sirve para distinguirlos.

Con este constructor, crear una persona se hace así:

```java
Persona p = new Persona("Lucía", LocalDate.of(2008, 3, 15), TipoSexo.FEMENINO);

//Cuando tengas el DNI, harás:
p.setDni("12345678Z");   // el DNI se asigna después (verás los setters en el paso 4)
```

`LocalDate.of(año, mes, día)` crea una fecha concreta.



## Paso 4. Getters y setters

Como los atributos son privados, desde `Main` no podemos escribir `p.nombre`. Para poder **consultarlos** y **modificarlos** creamos dos métodos por cada atributo. Fíjate en que **no llevan `static`**: trabajan con los datos de *un objeto concreto*.

**Getter**: devuelve el valor del atributo. Se llama `get` + nombre del atributo.

```java
public String getNombre() {
    return nombre;
}
```

**Setter**: recibe un valor nuevo y lo guarda en el atributo. Se llama `set` + nombre del atributo y es `void`.

```java
public void setNombre(String nombre) {
    this.nombre = nombre;
}
```

Así se usan desde `Main`:

```java
p.setNombre("Lucía María");
System.out.println(p.getNombre());   // muestra Lucía María
```

Escribe tú el getter y el setter de los otros tres atributos: `fechaNacimiento`, `dni` y `sexo`, y el getter `getEdad()`.

> **¿Y `setEdad`?** No existe. La edad es un campo calculado: no se puede "cambiar la edad" de alguien sin cambiar su fecha de nacimiento.
>
> **Ojo con `setFechaNacimiento`:** si cambia la fecha de nacimiento, la edad ya no es correcta. Por eso este setter, además de guardar la fecha, debe **volver a calcular la edad**:
>
> ```java
> public void setFechaNacimiento(LocalDate fechaNacimiento) {
>     this.fechaNacimiento = fechaNacimiento;
>     this.edad = calcularEdad();
> }
> ```

### Un setter que comprueba: `setDni`

Una ventaja de los setters es que **pueden comprobar el valor antes de guardarlo**. Si el atributo fuera público, cualquiera podría escribir `p.dni = "hola"`; con el setter, la propia clase decide qué es válido.

Un DNI válido tiene **9 caracteres: 8 cifras y una letra al final**. Por ejemplo, `"12345678Z"`. Tu `setDni` debe:

1. Comprobar que la longitud es 9 con `dni.length()`.
2. Comprobar que los 8 primeros caracteres son cifras con `Character.isDigit(...)`.
3. Comprobar que el último carácter es una letra con `Character.isLetter(...)`.
4. Si todo es correcto, guardar el DNI. Si no, mostrar un mensaje de error y **no** cambiar el atributo.

Recuerda que `dni.charAt(i)` devuelve el carácter de la posición `i` (la primera es la 0). Así funcionan estos métodos de `Character`:

```java
System.out.println(Character.isDigit('7'));    // true
System.out.println(Character.isDigit('Z'));    // false
System.out.println(Character.isLetter('Z'));   // true
```

Una forma de organizarlo es usar una variable `boolean valido` que empieza a `true` y se pone a `false` en cuanto algo falla:

```java
public void setDni(String dni) {
    boolean valido = true;
    if (dni.length() != 9) {
        valido = false;
    } else {
        // recorre las posiciones 0 a 7 comprobando que son cifras
        // comprueba que la posición 8 es una letra
    }
    if (valido) {
        this.dni = dni;
    } else {
        System.out.println("DNI no válido: " + dni);
    }
}
```

> Solo comprobamos el **formato** (8 cifras y una letra). Comprobar que la letra es la correcta para ese número es otro ejercicio.

---

## Paso 5. El método privado `calcularEdad()`

Aquí está la parte nueva. Necesitamos un método que calcule los años cumplidos **hoy** a partir de `fechaNacimiento`.

Java nos da dos herramientas:

- `LocalDate.now()` devuelve la fecha de hoy.
- `Period.between(fechaInicio, fechaFin)` calcula el periodo (años, meses y días) entre dos fechas. Con `.getYears()` nos quedamos solo con los años completos.

Ejemplo de cómo funcionan:

```java
LocalDate nacimiento = LocalDate.of(2008, 3, 15);
LocalDate hoy = LocalDate.now();
Period periodo = Period.between(nacimiento, hoy);
System.out.println(periodo.getYears());   // años cumplidos
```

Añade a `Persona` este método, que devuelve un `int` con los años cumplidos usando el atributo `fechaNacimiento`:

```java
private int calcularEdad() {
    // completa usando LocalDate.now() y Period.between(...)
}
```

Recuerda añadir arriba del archivo:

```java
import java.time.Period;
```

> **¿Por qué `private`?** Porque es un método **de uso interno**: solo lo necesitan el constructor y `setFechaNacimiento`. Desde `Main` no se puede llamar a `p.calcularEdad()`; quien quiera la edad usa `p.getEdad()`. Igual que los atributos, los métodos que no tienen que verse desde fuera se hacen privados.

> `Period.between` tiene en cuenta si ya ha pasado el cumpleaños este año. Alguien nacido el 20 de diciembre de 2008, el 13 de diciembre de 2026 tiene todavía **17** años, no 18.

---

## Paso 6. El método `imprimir()`

Queremos un método que muestre por pantalla todos los datos de la persona. No devuelve nada (`void`) y tampoco necesita parámetros, porque los datos ya los tiene el propio objeto:

```java
public void imprimir() {
    System.out.println("Nombre: " + nombre);
    System.out.println("DNI: " + dni);
    // ... completa con el resto de datos
}
```

Complétalo para que muestre también el sexo, la fecha de nacimiento y la edad, y una línea separadora al final. La edad la puedes mostrar con el atributo `edad`. La salida de una persona debe quedar así:

```
Nombre: Lucía
DNI: 12345678Z
Sexo: FEMENINO
Fecha de nacimiento: 2008-03-15
Edad: 18 años
--------------------
```

Para usarlo, se llama sobre un objeto concreto: `p.imprimir();`

---

## Paso 7. Probarlo todo en `Main`

Crea `Main.java` con un `main` que:

1. Cree **tres personas** distintas con `new` (al menos un hombre y una mujer, y alguna que todavía no haya cumplido años este año).
2. Imprima una de ellas con `imprimir()` **antes** de darle el DNI, para ver qué aparece.
3. Intente asignar a Lucía un DNI incorrecto (por ejemplo `"1234567Z"`, que solo tiene 7 cifras) y compruebe que sale el mensaje de error.
4. Asigne el DNI correcto a cada persona con `setDni(...)` y muestre los datos de todas con `imprimir()`.
5. Muestre solo el nombre y la edad de cada una usando los getters, con este formato:

```
Lucía tiene 18 años
```

6. Diga cuál de las tres personas es la **mayor**, comparando sus edades con `getEdad()`.

Recuerda importar `java.time.LocalDate` en `Main.java`.

### Salida esperada (aproximada)

Las edades dependen del día en que ejecutes el programa:

```
Nombre: Lucía
DNI: null
Sexo: FEMENINO
Fecha de nacimiento: 2008-03-15
Edad: 18 años
--------------------
DNI no válido: 1234567Z
Nombre: Lucía
DNI: 12345678Z
Sexo: FEMENINO
Fecha de nacimiento: 2008-03-15
Edad: 18 años
--------------------
Nombre: Carlos
DNI: 87654321X
Sexo: MASCULINO
Fecha de nacimiento: 2008-12-20
Edad: 17 años
--------------------
Nombre: Marta
DNI: 11223344B
Sexo: FEMENINO
Fecha de nacimiento: 1990-07-01
Edad: 36 años
--------------------

Lucía tiene 18 años
Carlos tiene 17 años
Marta tiene 36 años

La persona mayor es Marta
```

---

## Resumen de lo nuevo

| Concepto | Para qué sirve |
|---|---|
| `class` | Define un tipo nuevo: el molde de los objetos |
| `enum` | Un tipo con un conjunto cerrado de valores |
| `private` | Protege los atributos para que no se toquen desde fuera |
| Constructor | Da valores iniciales al crear un objeto con `new` |
| `this` | Se refiere al propio objeto (distingue atributo de parámetro) |
| Getter | Método para consultar un atributo privado |
| Setter | Método para modificar un atributo privado (y comprobar que el valor es válido) |
| Campo calculado | Atributo cuyo valor no se recibe, lo calcula la clase (`edad`) |
| Método privado | Método de uso interno de la clase (`calcularEdad()`) |
| Método de objeto (`imprimir()`) | Método sin `static` que trabaja con los datos de ese objeto |