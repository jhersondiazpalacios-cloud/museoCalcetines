package dam.accesodatos;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Calcetin {
    @Id @GeneratedValue
    private long id;
    private String color;
    private String talla;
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



    protected Calcetin() {
    }

    public Calcetin(String color, String talla, String material) {
        this.color = color;
        this.talla = talla;
        this.material = material;
        this.fechaDonacion=LocalDate.now();
    }

    public  void agregarEstampado(String estampado){
        estampados.add(estampado);
    }

    public long getId() {
        return id;
    }

    public String getTalla() {
        return talla;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    public LocalDate getFechaDonacion() {
        return fechaDonacion;
    }

    public List<String> getEstampados() {
        return estampados;
    }

    void setDonante(Donante donante){
        this.donante=donante;
    }
    void setSala(Sala sala){
        this.sala=sala;
    }
    public void emparejarCon(Calcetin otro){
        this.pareja=otro;
        otro.pareja=this;

    }


    public Donante getDonante() { return donante; }
    public Sala getSala() { return sala; }
    public Calcetin getPareja() { return pareja; }

}
