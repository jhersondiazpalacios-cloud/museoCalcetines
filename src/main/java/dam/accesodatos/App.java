package dam.accesodatos;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main( String[] args ) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("objectdb:museo.odb");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            Direccion dir = new Direccion("Calle Mayor 5", "Madrid", "28013");
            Donante donante = new Donante("María García", "maria@email.com", dir);
            Sala sala = new Sala("Sala principal", 1);
            Calcetin calcetin = new Calcetin("rojo", "39-42", "algodón");
            calcetin.agregarEstampado("rayas");
            calcetin.agregarEstampado("liso");

            em.persist(donante);
            em.persist(sala);
            em.persist(calcetin);

            Calcetin pareja=new Calcetin("azul", "39-42", "algodón");
            pareja.agregarEstampado("lunares");
            em.persist(pareja);
            calcetin.emparejarCon(pareja);

            em.getTransaction().commit();
            Donante leido = em.find(Donante.class, donante.getId());
            System.out.println("Donante: " + leido.getNombre());
            System.out.println("Calcetines donados: " + leido.getCalcetines().size());
            System.out.println("Ciudad: " + leido.getDireccion().getCiudad());

            Calcetin leidoCalc = em.find(Calcetin.class, calcetin.getId());
            System.out.println("Calcetin: " + leidoCalc.getColor()
                    + " talla " + leidoCalc.getTalla());
            System.out.println("Estampados: " + leidoCalc.getEstampados());
            System.out.println("Donante: " + leidoCalc.getDonante().getNombre());
            System.out.println("Sala: " + leidoCalc.getSala().getNombre());
            System.out.println("Pareja: " + leidoCalc.getPareja().getColor());



        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Error: " + e.getMessage());
        } finally {
            em.close();
            emf.close();

        }
    }
}
