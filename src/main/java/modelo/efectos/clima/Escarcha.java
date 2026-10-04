package modelo.efectos.clima;

import modelo.cartas.TipoAtaque;

public class Escarcha implements EfectoClima {
    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        if (tipoLinea == TipoAtaque.CUERPO_A_CUERPO) {
            return 1;
        }
        return fuerzaOriginal;
    }
}