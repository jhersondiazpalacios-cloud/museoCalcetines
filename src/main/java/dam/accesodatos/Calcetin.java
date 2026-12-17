package dam.accesodatos;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un calcetín desparejado donado al museo.
 * Guarda color, talla, material, fecha de donación y estampados.
 * Tiene relación con su donante, la sala donde se expone y,
 * como mucho, una pareja con la que puede reunificarse.
 */
@Entity
public class Calcetin {
    @Id @GeneratedValue
    private long id;
    private String color;
    private int talla;
    private String material;
    private LocalDate fechaDonacion;

    @ElementCollection
    private List<String> estampados=new ArrayList<>();
    @ManyToOne
    private Donante donante;
    @ManyToOne
    private Sala sala;

    @OneToOne
    private Calcetin pareja;



    /** Constructor vacío necesario para ObjectDB al cargar la entidad. */
    protected Calcetin() {
    }

    /**
     * Crea un calcetín desparejado con los datos de la donación.
     * La fecha se pone automáticamente a hoy.
     * @param color color del calcetín
     * @param talla talla del calcetín
     * @param material material del calcetín
     */
    public Calcetin(String color, int talla, String material) {
        this.color = color;
        this.talla = talla;
        this.material = material;
        this.fechaDonacion=LocalDate.now();
    }

    /**
     * Añade un estampado a la lista de estampados del calcetín.
     * @param estampado estampado a añadir
     */
    public  void agregarEstampado(String estampado){
        estampados.add(estampado);
    }

    /**
     * Devuelve el identificador del calcetín.
     * @return id del calcetín
     */
    public long getId() {
        return id;
    }

    /**
     * Devuelve la talla del calcetín.
     * @return talla del calcetín
     */
    public int getTalla() {
        return talla;
    }

    /**
     * Devuelve el color del calcetín.
     * @return color del calcetín
     */
    public String getColor() {
        return color;
    }

    /**
     * Devuelve el material del calcetín.
     * @return material del calcetín
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Devuelve la fecha en que se donó el calcetín.
     * @return fecha de donación
     */
    public LocalDate getFechaDonacion() {
        return fechaDonacion;
    }

    /**
     * Devuelve los estampados del calcetín.
     * @return lista de estampados
     */
    public List<String> getEstampados() {
        return estampados;
    }

    /** Asigna el donante al calcetín. */
    void setDonante(Donante donante){
        this.donante=donante;
    }

    /** Asigna la sala donde se expone el calcetín. */
    void setSala(Sala sala){
        this.sala=sala;
    }

    /**
     * Empareja este calcetín con el otro: cada uno queda como
     * pareja del otro.
     * @param otro calcetín con el que se empareja
     */
    public void emparejarCon(Calcetin otro){
        this.pareja=otro;
        otro.pareja=this;

    }

    /** Rompe la pareja de este calcetín, si tiene. */
    void desamparejar(){
        if(pareja!=null){
            pareja.pareja=null;
            pareja=null;

        }
    }

    /**
     * Devuelve el donante del calcetín.
     * @return donante del calcetín
     */
    public Donante getDonante() { return donante; }

    /**
     * Devuelve la sala donde está expuesto el calcetín.
     * @return sala del calcetín
     */
    public Sala getSala() { return sala; }

    /**
     * Devuelve la pareja del calcetín, o null si no tiene.
     * @return pareja del calcetín o null
     */
    public Calcetin getPareja() { return pareja; }

}
