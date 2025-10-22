public class Libro extends Publicacion{
    private String autor;


    //Constructor
    public Libro(String codigo, String titulo, int anioPublicacion, String autor){
        super(codigo, titulo, anioPublicacion);
        this.autor = autor;
    }

    // Getter y Setter
     public String getAutor(){
        return autor;
    }

    public void getAutor(String autor){
        this.autor = autor;
    }

    //polimorfismo
    public String mostrarDatos(){
        return "Libro: " + getTitulo()+ "- Autor: " + getAutor() + "- Año: "+ getAnioPublicacion();
    }


}
