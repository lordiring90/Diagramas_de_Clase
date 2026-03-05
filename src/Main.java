public class Main {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante("Munay");

        Universidad universidad = new Universidad("Universidad Cundinamarca", estudiante);

        universidad.mostrarInfo();

    }

}