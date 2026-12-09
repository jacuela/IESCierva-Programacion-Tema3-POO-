package ejercicio01;

import com.sun.security.jgss.GSSUtil;

public class Bicicleta {
    private final String propietario;
    private int revoluciones;
    private int pinonActual;

    //Constructor
    public Bicicleta (String propietario){
        this.propietario = propietario;
        this.pinonActual = 3;
        this.revoluciones = 0;
    }

    //Getter and Setter

    //Metodos
    public void pedalear(){
        if (this.revoluciones == 0){
            //La bici esta parada
            this.revoluciones = 1;
        }
        else{
            this.revoluciones = this.revoluciones * 2;
        }
    }

    public void frenar(){
        this.revoluciones = this.revoluciones / 2;
    }

    public void cambiarPinon(int pinon){
        if (pinon<1 || pinon>5){
            System.out.println("ERROR: no existe ese piñon ("+this.propietario+")");
        }
        else{
            this.pinonActual = pinon;
        }


    }

    public void mostrarVelocidad(){
        double velocidad = 0;

        switch (pinonActual){
            case 1:
                velocidad = this.revoluciones * 2;
                break;
            case 2:
                velocidad = this.revoluciones * 1.5;
                break;
            case 3:
                velocidad = this.revoluciones * 1;
                break;
            case 4:
                velocidad = this.revoluciones * 0.5;
                break;
            case 5:
                velocidad = this.revoluciones * 0.3;
                break;
        }

        //Una vez calculada la velocidad, la imprimo
        System.out.println("Bici de:"+this.propietario);
        System.out.println("  Velocidad actual = "+velocidad);
    }








}
