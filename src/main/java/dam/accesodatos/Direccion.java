package dam.accesodatos;

import jakarta.persistence.Embeddable;

/**
 * Clase embebible con la dirección de un donante
 * (calle, ciudad y código postal). No tiene tabla propia:
 * sus campos se guardan dentro de la fila del donante.
 */
@Embeddable
public class Direccion {
    private String calle;
    private String ciudad;
    private String codigoPostal;
    /** Constructor vacío necesario para ObjectDB al cargar la entidad. */
    protected Direccion(){}

    /**
     * Crea una dirección completa.
     * @param calle calle y número
     * @param ciudad ciudad
     * @param codigoPostal código postal
     */
    public Direccion(String calle, String ciudad, String codigoPostal) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    /**
     * Devuelve la calle.
     * @return calle de la dirección
     */
    public String getCalle() {
        return calle;
    }

    /**
     * Devuelve la ciudad.
     * @return ciudad de la dirección
     */
    public String getCiudad() {
        return ciudad;
    }

    /**
     * Devuelve el código postal.
     * @return código postal de la dirección
     */
    public String getCodigoPostal() {
        return codigoPostal;
    }
}
