package ejercicio02;

public class Inicio {
    public static void main(String[] args) {
        Cubo cubo1 = new Cubo(5);
        cubo1.pintar();
        cubo1.rellenar(4);
        cubo1.pintar();
        cubo1.rellenar(2);
        cubo1.vaciar();
        cubo1.pintar();


    }
}
