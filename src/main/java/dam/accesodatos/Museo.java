package dam.accesodatos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;


public class Museo {


    private final EntityManagerFactory emf;


    public Museo() {
        this("objectdb:museo.odb");
    }


    public Museo(String url) {
        this.emf = Persistence.createEntityManagerFactory(url);
    }


    public void cerrar() {

        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }


    EntityManagerFactory getEmf() {
        return emf;
    }


      public Sala guardarSala(String nombre, int planta){
        EntityManager em=emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Sala sala=new Sala(nombre, planta);
            em.persist(sala);
            em.getTransaction().commit();
            return sala;
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
      }



    public Sala buscarSala(long id) {
        EntityManager em = emf.createEntityManager();
        try {

            return em.find(Sala.class, id);
        } finally {
            em.close();
        }
    }

    public Donante guardarDonante(String nombre, String email, Direccion direccion){
        EntityManager em= emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donante donante=new Donante(nombre, email, direccion);
            em.persist(donante);
            em.getTransaction().commit();
            return donante;
        }finally {
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            em.close();
        }
    }



    public Calcetin donar(long idDonante, long idSala, String color, int talla, String material, List<String> estampados){
        EntityManager em= emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donante donante=em.find(Donante.class, idDonante);
            Sala sala=em.find(Sala.class, idSala);
            Calcetin calcetin=new Calcetin(color, talla, material);
            if(estampados!=null){
                calcetin.getEstampados().addAll(estampados);
            }
            donante.donar(calcetin);
            sala.exponer(calcetin);
            em.persist(calcetin);
            em.getTransaction().commit();
            return calcetin;

        }finally {
            if(em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            em.close();
        }
    }

    public  List<Calcetin> calcetinesDeColor(String color){
        EntityManager em= emf.createEntityManager();
        try {
            return em.createQuery("Select c from Calcetin c where c.color= :color", Calcetin.class).
                    setParameter("color", color).getResultList();
        }finally {
            em.close();
        }
    }

    public List<Calcetin>calcetinesSinPareja(long idSala){
        EntityManager em=emf.createEntityManager();
        try {
            return  em.createQuery("Select c from Calcetin c where c.sala.id= : idSala and c.pareja is null", Calcetin.class).setParameter(
                    "idSala",idSala).getResultList();

        }finally {
            em.close();
        }
    }


    public List<Donante> donantesDeCiudad(String ciudad){
        EntityManager em=emf.createEntityManager();
        try {
            return em.createQuery("Select d from Donante d where d.direccion.ciudad=:ciudad", Donante.class).setParameter(
                    "ciudad", ciudad).getResultList();

        }finally {
            em.close();
        }
    }

    public List<Object[]>calcetinesPorSala(){
        EntityManager em=emf.createEntityManager();
        try {
            return  em.createQuery("Select c.sala.nombre, count(c) from Calcetin c group by c.sala.nombre", Object[].class).getResultList();

        }finally {
            em.close();
        }
    }
}
