package dam.accesodatos;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa a una persona que dona calcetines al museo.
 * Guarda su nombre, email, dirección (embebida) y la lista de
 * calcetines que ha donado (relación 1-N con Calcetin).
 */
@Entity
public class Donante {
    @Id @GeneratedValue
    private long id;

    private String nombre;
    private String email;
    @Embedded
    private Direccion direccion;

    @OneToMany(mappedBy = "donante", cascade = CascadeType.PERSIST)
    private List<Calcetin> calcetines=new ArrayList<>();


    /** Constructor vacío necesario para ObjectDB al cargar la entidad. */
    protected Donante(){}

    /**
     * Crea un donante con sus datos de contacto.
     * @param nombre nombre completo del donante
     * @param email correo electrónico
     * @param direccion dirección postal del donante
     */
    public Donante(String nombre, String email, Direccion direccion) {
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;


    }

    /**
     * Devuelve el identificador del donante.
     * @return id del donante
     */
    public long getId() {
        return id;
    }

    /**
     * Devuelve el nombre del donante.
     * @return nombre del donante
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el email del donante.
     * @return correo electrónico del donante
     */
    public String getEmail() {
        return email;
    }

    /**
     * Devuelve la dirección del donante.
     * @return dirección completa del donante
     */
    public Direccion getDireccion() {
        return direccion;
    }

    /**
     * Registra un calcetín como donado por este donante.
     * @param c calcetín donado
     */
    public void donar(Calcetin c){
        calcetines.add(c);
        c.setDonante(this);
    }

    /**
     * Devuelve los calcetines que ha donado.
     * @return lista de calcetines del donante
     */
    public List<Calcetin> getCalcetines(){
        return calcetines;
    }
}
