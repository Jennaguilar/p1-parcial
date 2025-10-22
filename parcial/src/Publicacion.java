public class Publicacion {
    // Encapsulado aplicando private a los atributos
    private String codigo;
    private String titulo;
    private int anioPublicacion;



    //constructor 
    public Publicacion(String codigo, String titulo, int anioPublicacion){
        this.codigo = codigo;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
    }

    //Getter y setters
    public String getCodigo(){
        return codigo;
    }

    public void getCodigo(String codigo){
        this.codigo = codigo;
    }

     public String getTitulo(){
        return titulo;
    }

    public void getTitulo(String titulo){
        this.titulo = titulo;
    }


     public int getAnioPublicacion(){
        return anioPublicacion;
    }

    public void getAnioPublicacion(int anioPublicacion){
        this.anioPublicacion = anioPublicacion;
    }

    // metodo 
    public String mostrarDatos(){
        return "Publicacion: "+ this.codigo + "- Titulo: "+ this.titulo + "- Año: "+ this.anioPublicacion;
    }

}
