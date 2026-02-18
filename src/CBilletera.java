/**
 * Esta clase representa una billetera digítal que posee un saldo
 * dicha billetera se le puede añadir dinero y pagar con el saldo
 * se le añada
 * @Author: Juan Camilo Benitez
 * @Version: 1.0
 */


public class CBilletera {

    double saldo = 0;

    public static void main(String[] args) {

        CBilletera miBilletera = new CBilletera();
        System.out.println("Saldo inicial: " + miBilletera.saldo);

        miBilletera.anadirDinero(-20);
        miBilletera.anadirDinero(50);
        miBilletera.anadirDinero(100);
        miBilletera.anadirDinero(200);

        System.out.println("Saldo tras ingresos: " + miBilletera.saldo);

        miBilletera.pagar(80);
        System.out.println("Saldo final: " + miBilletera.saldo);
    }

    /**
     * Metodo que permite añadir dinero a la billetera
     * @param cantidad cantidad a añadir
     * @return codigoError devuelve el código de error según corresponda
     */


    public int anadirDinero(double cantidad) {
        int codigoError;

        if (cantidad < 0) {
            System.out.println("No se puede añadir una cantidad negativa");
            codigoError = 1;
        }
        else if (cantidad == -7) {
            System.out.println("Error especial de pruebas");
            codigoError = 2;
        }
        else {
            saldo = saldo + cantidad;
            codigoError = 0;
        }

        return codigoError;
    }

    /**
     * Metodo que sirve para pagar la cantidad que indiquemos
     * dicho metodo está condicionado por si se paga una cantidad
     * negativa o se paga una cantidad mayor al saldo disponible
     * @param cantidad cantidad a pagar
     */


    public void pagar(double cantidad) {

        if (cantidad <= 0) {
            System.out.println("No se puede pagar una cantidad negativa");
        }
        else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente");
        }
        else {
            saldo = saldo - cantidad;
        }
    }
}
