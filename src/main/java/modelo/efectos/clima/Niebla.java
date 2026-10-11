package modelo.efectos.clima;

import modelo.cartas.TipoAtaque;

public class Niebla implements EfectoClima {
    @Override
    public String getDescripcion() {
        return "Niebla. Fija en 1 el daño de cada criatura de distancia de ambos jugadores mientras esté activo.";
    }

    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        if (tipoLinea == TipoAtaque.DISTANCIA) {
            return 1;
        }
        return fuerzaOriginal;
    }
}