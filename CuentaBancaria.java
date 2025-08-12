public class CuentaBancaria {
    public static void main(String[] args) {
        // Variables de cuenta 1
        String titular1 = "Miguel Díaz";
        String numeroCuenta1 = "123456789";
        double saldo1 = 1500.0;

        // Variables de cuenta 2
        String titular2 = "Mateo Gómez";
        String numeroCuenta2 = "987654321";
        double saldo2 = 800.0;

        // Mostrar información inicial
        System.out.println("Titular: " + titular1 + ", Cuenta: " + numeroCuenta1 + ", Saldo: $" + saldo1);
        System.out.println("Titular: " + titular2 + ", Cuenta: " + numeroCuenta2 + ", Saldo: $" + saldo2);

        // Depósito
        double montoDeposito = 500;
        if (montoDeposito > 0) {
            saldo1 += montoDeposito;
            System.out.println("Depósito exitoso de $" + montoDeposito + " en cuenta de " + titular1);
        }

        // Retiro
        double montoRetiro = 200;
        if (montoRetiro > 0 && montoRetiro <= saldo1) {
            saldo1 -= montoRetiro;
            System.out.println("Retiro exitoso de $" + montoRetiro + " en cuenta de " + titular1);
        }

        // Transferencia
        double montoTransferencia = 300;
        if (montoTransferencia > 0 && montoTransferencia <= saldo1) {
            saldo1 -= montoTransferencia;
            saldo2 += montoTransferencia;
            System.out.println("Transferencia de $" + montoTransferencia + " de " + titular1 + " a " + titular2 + " realizada con éxito.");
        }

        // Mostrar información final
        System.out.println("\nDespués de las operaciones:");
        System.out.println("Titular: " + titular1 + ", Cuenta: " + numeroCuenta1 + ", Saldo: $" + saldo1);
        System.out.println("Titular: " + titular2 + ", Cuenta: " + numeroCuenta2 + ", Saldo: $" + saldo2);
    }
}
