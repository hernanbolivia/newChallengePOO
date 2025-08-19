package dia2.book;

public class Main {
    public static void main(String[] args) {

        //Crear instancias
        Libro libro1 = new Libro(
                "Mi Planta de Naranja Lima",
                "Paulo De Vasconselos",
                2007,
                256.30);

        Libro libro2 = new Libro(
                "Mi Papá También",
                "R.R",
                1998,
                25.60);

        Libro libro3 = new Libro(
                "Y tu mamá también",
                "Varios",
                2005,
                45.90
        );

        libro1.mostrarDetalles();
        libro2.mostrarDetalles();
        libro3.mostrarDetalles();

    }
}
