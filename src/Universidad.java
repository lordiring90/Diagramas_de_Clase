public class Universidad {

    String nombre;
    Estudiante estudiante;

    public Universidad(String nombre, Estudiante estudiante){
        this.nombre = nombre;
        this.estudiante = estudiante;
    }

    public void mostrarInfo(){
        System.out.println("Universidad: " + nombre);
        System.out.println("Estudiante: " + estudiante.nombre);


    }
}