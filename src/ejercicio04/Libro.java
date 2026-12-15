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
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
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
