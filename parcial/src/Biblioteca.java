public class Biblioteca {

    // Ordenamiento 
    public void ordenarPorAnio(Publicacion[] lista){
        for(int i = 0; i < lista.length -1; i++){
            for(int j = 0; j < lista.length - 1 -i; j++){
               if(lista[j].getAnioPublicacion() < lista[j+1].getAnioPublicacion()){
                Publicacion aux = lista[j];
                lista[j] = lista[j+1];
                lista[j+1] = aux;
               } 
            }
        }
    }


    // Busqueda 
    public Publicacion buscarPorTitulo(Publicacion[] lista, String titulo){
            for(Publicacion publicacion : lista){
                if(publicacion.getTitulo().equalsIgnoreCase(titulo)){
                    return publicacion;
                }
       
        
    } return null;
}
}


