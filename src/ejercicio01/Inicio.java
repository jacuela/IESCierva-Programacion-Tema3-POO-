package ejercicio01;

import java.time.LocalDate;

public class Inicio {
    public static void main(String[] args) {
        Persona cuello = new Persona("Juan Antonio",
                        LocalDate.of(1979,11,8),
                        TipoSexo.MASCULINO);

        cuello.setDni("48481122xxx");
        cuello.setDni("48481111H");
        cuello.imprimir();

        System.out.println("=================");
        LocalDate fecha = LocalDate.of(3000,1,1);
        Persona persona2 = new Persona("Rodolfe", fecha, TipoSexo.OTRO);
        persona2.imprimir();






    }

}
