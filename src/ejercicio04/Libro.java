package ejercicio04;

public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int año;

    //Constructor1
    public Libro(String isbn, String tit, String aut, int año){
        if (checkISBN(isbn)){
            this.isbn = isbn;
        }else{
            System.out.println("ERROR: isbn incorrecto");
            this.isbn = null;
        }
        this.titulo = tit;
        this.autor = aut;
        this.año = año;
    }

    //Constructor2
    public Libro(String tit, String aut, int año){
        this.isbn = null;
        this.titulo=tit;
        this.autor=aut;
        this.año=año;
    }

    //Metodo que devuelve la cita bibliográfica
    public String citaBibliografica(){
        String apellido;
        String inicialesNombre;

        //Voy a sacarme el apellido y las iniciales del nombre
        String[] partes = this.autor.split(" ");
        if (partes.length == 2){
            apellido = partes[1];
            inicialesNombre = partes[0].charAt(0)+".";
        }
        else { //if (partes.length == 3){
            apellido = partes[2];
            inicialesNombre = partes[0].charAt(0)+"."+partes[1].charAt(0)+".";
        }


        StringBuilder sb = new StringBuilder();
        sb.append(apellido);
        sb.append(",");
        sb.append(inicialesNombre);
        sb.append(" (");
        sb.append(this.año);
        sb.append("). ");
        sb.append(this.titulo);
        sb.append("(");
        if (this.isbn==null){
            sb.append("sin isbn");
        }
        else{
            sb.append(this.isbn);
        }
        sb.append(")");
        //Una vez creado el string builder, lo paso a String
        String citabibliografica = sb.toString();
        return citabibliografica;

    }

    //Metodo para saber si un isbn es correcto
    private boolean checkISBN(String isbn){
        //Primero compruebo que son 5 caracteres
        if (isbn.length() != 5){
            return false;
        }
        //Luego compruebo que tienen formato LLDDD
        for (int i = 0; i < isbn.length(); i++) {
            char c = isbn.charAt(i); //caracter actual
            if (i==0 || i==1){
                //estámos en los dos primeros caracteres.
                //Deben ser letras
                if (!Character.isLetter(c)){
                    return false;
                }
            }
            else{
                //estamos en el resto. Deben ser dígitos
                if (!Character.isDigit(c)){
                    return false;
                }
            }
        }
        return true;

    }


    //Getters and Setters
    public String getIsbn() {
        if (this.isbn == null){
           String salida = String.format("*** %s no tiene ISBN",this.titulo);
           //String salida = "*** "+this.titulo+" no tiene ISBN";
           return salida;
        }else{
            return isbn;
        }
    }

    public void setIsbn(String isbn) {
        if (checkISBN(isbn)){
            this.isbn = isbn;
        }else{
            System.out.println("  !ERROR: isbn incorrecto");
        }

    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }
}
