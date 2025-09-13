public class CuentaBancaria {
    // Atributo privado
    private double saldo;

    // Constructor (inicializa el saldo en 0)
    public CuentaBancaria() {
        this.saldo = 0.0;
    }

    // Método para depositar
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    // Método para retirar
    public void retirar(double monto) {
        if (monto > saldo) {
            System.out.println("Fondos insuficientes. No se puede retirar " + monto);
        } else if (monto <= 0) {
            System.out.println("El monto a retirar debe ser positivo.");
        } else {
            saldo -= monto;
        }
    }

    // Getter del saldo
    public double getSaldo() {
        return saldo;
    }

    // Método main para probar la clase
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        cuenta.depositar(500);
        cuenta.retirar(200);
        System.out.println("Saldo: " + cuenta.getSaldo()); // debe imprimir 300
    }
}
