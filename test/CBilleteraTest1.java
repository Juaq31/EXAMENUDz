import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CBilleteraTest1 {

    @Test
    void anadirDineroCantidadPositiva() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(100);
        assertEquals(100, miBilletera.saldo);
        System.out.println(miBilletera.saldo);
    }

    @Test
    void anadirDineroCantidadnegativa() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(-10);
        assertEquals(0, miBilletera.saldo);
    }

    @Test
    void anadirDineroCantidadNegativaEspecial() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(-7);
        assertEquals(0, miBilletera.saldo);
    }

    @Test
    void anadirDineroCantidadNeutra() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(0);
        assertEquals(0, miBilletera.saldo);
        System.out.println(miBilletera.saldo);
    }

    @Test
    void pagarCantidadNegativa() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.pagar(-10);
        assertEquals(0,miBilletera.saldo);
    }

    @Test
    void pagarCantidadMayorAlSaldo() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(100);
        miBilletera.pagar(120);
        assertEquals(100,miBilletera.saldo);
    }

    @Test
    void pagarCantidaMenorAlSaldo() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(100);
        miBilletera.pagar(10);
        assertEquals(90,miBilletera.saldo);
        System.out.println(miBilletera.saldo);
    }
    @Test
    void pagarCantidadEspecial() {
        CBilletera miBilletera = new CBilletera();
        miBilletera.anadirDinero(100);
        miBilletera.pagar(0.14164543);
        assertEquals(99.85835457,miBilletera.saldo);
        System.out.println(miBilletera.saldo);
    }

}