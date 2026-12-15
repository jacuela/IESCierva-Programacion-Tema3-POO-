package ejercicio02;

public class Cubo {
    private final int CAPACIDAD_MAX;
    private int litros;

    public Cubo (int capacidad_max){
        this.CAPACIDAD_MAX = capacidad_max;
        this.litros = 0;
    }

    //Metodos
    public void llenar(){
        this.litros = this.CAPACIDAD_MAX;
    }

    public void vaciar(){
        this.litros = 0;
    }

    public void rellenar(int litros_añadidos){
        int suma = this.litros + litros_añadidos;

        if (suma > this.CAPACIDAD_MAX){
            //this.litros = this.CAPACIDAD_MAX;
            System.out.println("Demasiado liquido. Se desborda");
        }else{
            this.litros = this.litros + litros_añadidos;
        }
    }

    public void pintar(){
        for (int nivel = this.CAPACIDAD_MAX; nivel > 0; nivel--) {
            if (this.litros >=nivel){
                System.out.println("#~~~~~~#");
            }
            else{
                System.out.println("#      #");
            }
        }
        System.out.println("########");
        System.out.println();

    }


    //Getter and Setter
    public int getCAPACIDAD_MAX() {
        return CAPACIDAD_MAX;
    }

    public int getLitros() {
        return litros;
    }

    public void setLitros(int litros) {
        this.litros = litros;
    }
}
