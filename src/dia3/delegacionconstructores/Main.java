package dia3.delegacionconstructores;

public class Main {
    public static void main(String[] args) {

        Persona persona = new Persona();
        Persona persona2 = new Persona("Juana");
        Persona persona3 = new Persona(45);
        Persona persona4 = new Persona("Nat",18);

        System.out.println("Persona 1: Nombre: " +  persona.getNombre() + ", edad: " + persona.getEdad());
        System.out.println("Persona 2: Nombre: " + persona2.getNombre() + ", edad: " + persona2.getEdad());
        System.out.println("Persona 3: Nombre: " + persona3.getNombre() + ", edad: " + persona3.getEdad());
        System.out.println("Persona 4: Nombre: " + persona4.getNombre() + " , edad: " + persona4.getEdad());
    }
}
