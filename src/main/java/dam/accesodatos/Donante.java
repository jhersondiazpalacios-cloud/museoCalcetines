package dam.accesodatos;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Donante {
    @Id @GeneratedValue
    private long id;

    private String nombre;
    private String correoElectronico;
    @Embedded
    private Direccion direccion;

    @OneToMany(mappedBy = "donante")
    private List<Calcetin> calcetines=new ArrayList<>();


    protected Donante(){}

    public Donante(String nombre, String correoElectronico, Direccion direccion) {
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.direccion = direccion;


    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void donar(Calcetin c){
        calcetines.add(c);
        c.setDonante(this);
    }
    public List<Calcetin> getCalcetines(){
        return calcetines;
    }
}
