public class Revista extends Publicacion implements Prestamo {
    private int numeroEdicion;



    //Constructor
    public Revista(String codigo, String titulo, int anioPublicacion, int numeroEdicion){
        super(codigo, titulo, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
    }


    // Getter y Setter
     public int getNumeroEdicion(){
        return numeroEdicion;
    }

    public void getNumeroEdicion(int numeroEdicion){
        this.numeroEdicion = numeroEdicion;
    }


    //polimorfismo
    @Override
    public String mostrarDatos(){
        return "Revista: "+getTitulo()+ "- Edición N°: "+ getNumeroEdicion()+ "- Año: "+ getAnioPublicacion();
    }

     @Override
    public String tipoPrestamo(){
        return "Préstamo por 7 días";
    }
}
