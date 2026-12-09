package ejercicio01;

public class Inicio {
    public static void main(String[] args) {
        Bicicleta miBici = new Bicicleta("Ana");
        Bicicleta tuBici = new Bicicleta("Elena");

        //Pedaleo 2 veces con miBici y cambio a piñon2
        miBici.pedalear();
        miBici.pedalear();
        miBici.cambiarPinon(2);

        miBici.mostrarVelocidad();

        //Pedaleo 3 veces con tuBici y cambio a piñon6
        tuBici.pedalear();tuBici.pedalear();tuBici.pedalear();
        tuBici.cambiarPinon(6);
        //tuBici.cambiarPinon(5);

        tuBici.mostrarVelocidad();





    }
}
