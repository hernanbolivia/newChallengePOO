package dia3.practica;

public class MainCuentas {
    public static void main(String[] args) {

        //Objetos
        CuentaBancaria cuenta1 = new CuentaBancaria();
        CuentaBancaria cuenta2 = new CuentaBancaria("Hernán");
        CuentaBancaria cuenta3 = new CuentaBancaria("Ana Gómez",789.55);

        //Details cuenta of clients
        System.out.println("\n***Datos de los titulares***");
        System.out.println("\nCuenta 1: Titular: " + cuenta1.getTitular() + ", balance: " + cuenta1.getBalance());

        System.out.println("Cuenta 2: Titular: " + cuenta2.getTitular() + ", balance: " + cuenta2.getBalance());

        System.out.println("Cuenta 3: Titular: " + cuenta3.getTitular() + ", balance: " + cuenta3.getBalance());

        //Operations
        cuenta2.depositarDinero(400);
        cuenta3.retirarDinero(100);

        //Details after operations in the bank
        System.out.println("\n***Detalle de las cuentas, después de las operaciones***");

        System.out.println("\nCuenta 2: Titular: " + cuenta2.getTitular() + ", balance: " + cuenta2.getBalance());
        System.out.println("Cuenta 3: Titular: " + cuenta3.getTitular() + ", balance: " + cuenta3.getBalance());



    }
}
