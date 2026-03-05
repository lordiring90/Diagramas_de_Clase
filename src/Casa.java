public class Casa {

    Habitacion habitacion;

    public Casa(){
        habitacion = new Habitacion("Habitacion principal");
    }

    public void mostrarHabitacion(){
        System.out.println("La casa tiene: " + habitacion.nombre);
    }

}