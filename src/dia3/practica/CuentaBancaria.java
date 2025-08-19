package dia3.practica;

public class CuentaBancaria {

    private String titular;
    private double balance;

    public CuentaBancaria() {
        this("Desconocido",0);
    }

    public CuentaBancaria(double balance) {
        this("Desconocido",balance);
    }

    public CuentaBancaria(String titular) {
        this(titular,0);
    }

    public CuentaBancaria(String titular, double balance) {
        this.titular = titular;
        this.balance = balance;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void depositarDinero(double monto){
        if(monto>=0){
            this.balance += monto;
        }

    }

    public boolean retirarDinero(double monto){
        if(monto > 0 && monto <= this.balance){
            this.balance -= monto;
            return true;
        }

        return false;
    }



}
