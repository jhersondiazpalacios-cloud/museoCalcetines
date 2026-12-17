package dam.accesodatos;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa una sala del museo.
 * Guarda su nombre, la planta en la que está y la lista de calcetines
 * que se exponen en ella (relación 1-N con Calcetin).
 */
@Entity
public class Sala {
    @Id
    @GeneratedValue
    private long id;
    private String nombre;
    private int planta;
    @OneToMany(mappedBy = "sala", cascade = CascadeType.PERSIST)
    private List<Calcetin> calcetines=new ArrayList<>();


    /** Constructor vacío necesario para ObjectDB al cargar la entidad. */
    public Sala(){}

    /**
     * Crea una sala con el nombre y la planta indicados.
     * @param nombre nombre de la sala
     * @param planta planta del edificio donde está
     */
    public Sala(String nombre, int planta) {
        this.nombre = nombre;
        this.planta = planta;
    }

    /**
     * Devuelve el identificador de la sala.
     * @return id de la sala
     */
    public long getId() {
        return id;
    }

    /**
     * Devuelve el nombre de la sala.
     * @return nombre de la sala
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la planta de la sala.
     * @return planta de la sala
     */
    public int getPlanta() {
        return planta;
    }

    /**
     * Pone un calcetín a exposición en esta sala.
     * @param c calcetín que pasa a estar en la sala
     */
    public void exponer(Calcetin c){
        calcetines.add(c);
        c.setSala(this);
    }

    /**
     * Devuelve los calcetines expuestos en la sala.
     * @return lista de calcetines de la sala
     */
    public List<Calcetin>getCalcetines(){
        return calcetines;
    }
}
