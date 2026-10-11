package modelo.efectos.clima;

import modelo.cartas.TipoAtaque;

public class Escarcha implements EfectoClima {
    @Override
    public String getDescripcion() {
        return "Escarcha. Fija en 1 el daño de cada criatura de cuerpo a cuerpo de ambos jugadores mientras esté activo.";
    }

    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        if (tipoLinea == TipoAtaque.CUERPO_A_CUERPO) {
            return 1;
        }
        return fuerzaOriginal;
    }
}