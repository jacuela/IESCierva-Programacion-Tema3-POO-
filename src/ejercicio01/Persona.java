package ejercicio01;

import java.time.LocalDate;
import java.time.Period;

public class Persona {
    //Atributos
    private String nombre;
    private LocalDate fechaNac;
    private String dni;
    private TipoSexo sexo;
    private int edad;  //calculado

    //Construnctor
    public Persona(String nombre, LocalDate fechaNac,TipoSexo sexo){
        this.nombre = nombre;
        this.fechaNac = fechaNac;
        this.dni = null; //por defecto null
        this.sexo = sexo;
        this.edad = calcularEdad();

    }

    //Metodos
    private int calcularEdad(){
        //Metodo privado que calcula la edad usando la fecha de
        //nacimiento
        int edad;

        LocalDate hoy = LocalDate.now();
        Period periodo = Period.between(this.fechaNac,hoy);
        edad = periodo.getYears();

        return edad;

    }

    public void imprimir(){
        System.out.println("--------------------------");
        System.out.println("NOMBRE:"+this.nombre);
        System.out.println("FECHA NAC:"+this.fechaNac);
        System.out.println("EDAD:"+this.edad);
        System.out.println("SEXO:"+this.sexo);
        System.out.println("DNI:"+this.dni);
        System.out.println("--------------------------");

    }


    //Getter and Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
        this.edad = calcularEdad();
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        //Antes de asignar el dni, debo comprobar
        //que es válidp
        //Tiene 9 carateres, 8 digitos y 1 letra

        boolean dniOK = true;

        if (dni.length() != 9){
            System.out.println("ERROR: dni no valido. Tamaño incorrecto");
            dniOK = false;
        }else {
            //Comparo los primeros 8 digitos
            for (int i = 0; i < dni.length()-1; i++) {
                char c = dni.charAt(i);
                if (!Character.isDigit(c)){
                    System.out.println("ERROR: 8 digitos");
                    dniOK = false;
                    break;
                }
            }
            //Comparo el ultimo caracter
            char letra = dni.charAt(8);
            if (!Character.isLetter(letra)){
                System.out.println("ERROR: falta la letra");
                dniOK = false;
            }
        }

        if (dniOK) {
            this.dni = dni;
        }
    }

    public TipoSexo getSexo() {
        return sexo;
    }

    public void setSexo(TipoSexo sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }


}
