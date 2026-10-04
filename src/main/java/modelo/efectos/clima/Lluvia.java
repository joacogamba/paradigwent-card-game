package modelo.efectos.clima;

import modelo.cartas.TipoAtaque;

public class Lluvia implements EfectoClima {
    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        if (tipoLinea == TipoAtaque.ASEDIO) {
            return 1;
        }
        return fuerzaOriginal;
    }
}