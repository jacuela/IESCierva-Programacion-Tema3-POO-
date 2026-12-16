package ejercicio04;

import java.util.ArrayList;

public class Inicio {
    public static void main(String[] args) {

        //====== PARTE1 =======
//        Libro libro1 = new Libro("El hobbit","Jhon Ronald Tolkien",1937);
//        Libro libro2 = new Libro("LX123","Moby Dick","Herman Melvill",1851);
//        Libro libro3 = new Libro("Momo","Michael Ende",1973);
//
//        libro1.setIsbn("FW002");
//        System.out.println(libro1.citaBibliografica());
//        System.out.println(libro2.citaBibliografica());
//        System.out.println(libro3.citaBibliografica());
//        System.out.println("ISBN del libro3:"+libro3.getIsbn());
//
//        libro1 = libro2;
//        System.out.println(libro1.citaBibliografica());
//        System.out.println(libro2.citaBibliografica());
//        System.out.println(libro3.citaBibliografica());

          //=====PARTE2=========
          //no la hago porque no me gusta y no se usa de esa forma


          //======PARTE3======
          ArrayList<Libro> listaLibros = new ArrayList<>();

          //Libro libro1 = new Libro("El hobbit","Jhon Ronald Tolkien",1937);
          //listaLibros.add(libro1);

      listaLibros.add(new Libro("El hobbit","Jhon Ronald Tolkien",1937));
      listaLibros.add(new Libro("LX123","Moby Dick","Herman Melvill",1851));
      listaLibros.add(new Libro("Momo","Michael Ende",1973));

//      for (int i = 0; i < listaLibros.size(); i++) {
//          Libro libro = listaLibros.get(i);
//          System.out.println(libro.citaBibliografica());
//      }

      for (Libro libro:listaLibros){
          System.out.println(libro.citaBibliografica());
      }

        System.out.println();
        System.out.println("Titulos que empiezan por M:");
        for (Libro libro : listaLibros) {
            if (libro.getTitulo().charAt(0)=='M'){
                System.out.println(" -"+libro.getTitulo());
            }

        }




    }



}
