package dia2;

public class Main {
    public static void main(String[] args) {

        //Crear instancias (objetos)

        Persona persona1 = new Persona(
                "Hernán",
                34,
                "Profesor");

        Persona persona2 = new Persona(
                "Juan",
                45,
                "Ingeniero de Sistemas"
        );

        Persona persona3 = new Persona(
                "Héctor",
                40,
                "Profesor"
        );

        //Mostrar los datos

        persona1.mostrarDetalles();
        System.out.println();
        persona2.mostrarDetalles();
        System.out.println();
        persona3.mostrarDetalles();
    }
}
