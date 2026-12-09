package dam.accesodatos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Sala {
    @Id
    @GeneratedValue
    private long id;
    private String nombre;
    private int planta;
    @OneToMany(mappedBy = "sala")
    private List<Calcetin> calcetines=new ArrayList<>();


    public Sala(){}

    public Sala(String nombre, int planta) {
        this.nombre = nombre;
        this.planta = planta;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPlanta() {
        return planta;
    }
    public void exponer(Calcetin c){
        calcetines.add(c);
        c.setSala(this);
    }
    public List<Calcetin>getCalcetines(){
        return calcetines;
    }
}
