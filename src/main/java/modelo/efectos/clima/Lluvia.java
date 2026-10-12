package modelo.efectos.clima;

import modelo.cartas.TipoAtaque;

public class Lluvia implements EfectoClima {
    @Override
    public String getDescripcion() {
        return "Lluvia. Fija en 1 el daño de cada criatura de asedio de ambos jugadores mientras esté activo.";
    }

    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        if (tipoLinea == TipoAtaque.ASEDIO) {
            return 1;
        }
        return fuerzaOriginal;
    }
}
