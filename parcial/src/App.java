public class App {
    public static void main(String[] args) throws Exception {
        
        Biblioteca Libritos = new Biblioteca();

        Libro lib1 = new Libro("001", "Harry Potter", 2012, "Noemi Gonzalez");
        Libro lib2 = new Libro("001", "Harry Potter", 2012, "Noemi Gonzalez");
        Revista rev1 = new Revista("005", "Bellas Art", 2020, 3);


        Publicacion[] inventario = {lib1, lib2, rev1};
        

        Libritos.ordenarPorAnio(inventario);
    } 
}
