package modelo.efectos.clima;

import modelo.cartas.TipoAtaque;

public class Niebla implements EfectoClima {
    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        if (tipoLinea == TipoAtaque.DISTANCIA) {
            return 1;
        }
        return fuerzaOriginal;
    }
}