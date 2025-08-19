package dia3;

public class Main {
    public static void main(String[] args) {

        Persona persona1 = new Persona("Hernán");
        Persona persona2 = new Persona("Juan",45);
        Persona persona3 = new Persona("Roberto", 34);
        Persona persona4 = new Persona(45);

        System.out.println("Persona 1: Nombre: " + persona1.getNombre() + ", edad: " + persona1.getEdad());
        System.out.println("Persona 2: Nombre: " + persona2.getNombre() + ", edad: " + persona2.getEdad());
        System.out.println("Persona 3: Nombre: " + persona3.getNombre() + ", edad: " + persona3.getEdad());
        System.out.println("Persona 4: Nombre:" + persona1.getNombre() + ", edad: " + persona4.getEdad());

    }
}
