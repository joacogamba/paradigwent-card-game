package controlador;

import modelo.cartas.Carta;

public class CatalogoImagenes {

    public static String obtenerRuta(Carta carta) {
        String carpeta;

        switch (carta.getFaccion()) {
            case REINOS_DEL_NORTE:
                carpeta = "reinos_del_norte";
                break;
            case MONSTRUOS:
                carpeta = "monstruos";
                break;
            case NILFGAARD:
                carpeta = "nilfgaard";
                break;
            default:
                throw new IllegalArgumentException("Facción desconocida");
        }

        String numero = String.format(
                "%02d",
                Integer.parseInt(carta.getId().substring(2))
        );

        return "/imagenes/cartas/" + carpeta + "/" + numero + ".png";
    }
}