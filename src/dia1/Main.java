package dia1;

public class Main {
    public static void main(String[] args) {

        //Crear un objeto
        Automovil auto1 = new Automovil(
                "Toyota",
                "Hilux",
                1991,
                2893.2
                );

        Automovil auto2 = new Automovil(
                "Renault",
                "tap",
                2017,
                2583.45
                );

        auto1.mostrarDetalles();
        System.out.println("\n");
        auto2.mostrarDetalles();
        System.out.println("----------");

        //Implementando los métodos Getter y Setter
        System.out.println(auto1.getPrecio());
        auto1.setPrecio(25000.00);
        System.out.println(auto1.getPrecio());

    }
}
