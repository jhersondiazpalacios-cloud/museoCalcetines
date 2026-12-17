package dam.accesodatos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

/**
 * Gestión del Museo del Calcetín Desparejado.
 *
 * <p>Guarda los datos en ObjectDB mediante JPA. Todas las operaciones de
 * escritura  se hacen dentro de una transacción,
 * y cada método crea su propio  EntityManager y lo cierra en un
 * finally para no dejar conexiones abiertas.
 */
public class Museo {


    private final EntityManagerFactory emf;

    /**
     * Crea un museo con la base de datos por defecto
     */
    public Museo() {
        this("objectdb:museo.odb");
    }

    /**
     * Crea un museo y abre la conexión con la URL indicada.
     *
     * @param url  de la base de datos
     */
    public Museo(String url) {
        this.emf = Persistence.createEntityManagerFactory(url);
    }

    /**
     * Cierra la fábrica de EntityManager y, con ella, la conexión a la base de datos.
     * Se llama siempre al final, también cuando ha habido errores.
     */
    public void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    /**
     * Devuelve la fábrica de EntityManager. Solo se usa desde la clase
     * para abrir un EntityManager propio.
     *
     * @return la fábrica de EntityManager
     */
    EntityManagerFactory getEmf() {
        return emf;
    }

    /**
     * Guarda una sala nueva en la base de datos.
     *
     * @param nombre nombre de la sala
     * @param planta planta en la que está (0, 1, ...)
     * @return la sala guardada, con su id ya asignado
     */
    public Sala guardarSala(String nombre, int planta) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Sala sala = new Sala(nombre, planta);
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

    /**
     * Busca una sala por su id.
     *
     * @param id id de la sala
     * @return la sala, o  null si no existe
     */
    public Sala buscarSala(long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Sala.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * Guarda un donante nuevo con su dirección.
     *
     * @param nombre   nombre del donante
     * @param email    correo electrónico
     * @param direccion dirección del donante (objeto embebido)
     * @return el donante guardado, con su id ya asignado
     */
    public Donante guardarDonante(String nombre, String email, Direccion direccion) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donante donante = new Donante(nombre, email, direccion);
            em.persist(donante);
            em.getTransaction().commit();
            return donante;
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }

    /**
     * Crea un calcetín con la fecha de hoy, lo asigna a su donante y a la sala
     * indicada, y lo guarda.
     *
     * @param idDonante  id del donante
     * @param idSala     id de la sala donde se expone
     * @param color      color del calcetín
     * @param talla      talla del calcetín
     * @param material   material (algodón, lana, ...)
     * @param estampados lista de estampados; puede ser vacía o  null si es liso
     * @return el calcetín guardado, con su id ya asignado
     */
    public Calcetin donar(long idDonante, long idSala, String color, int talla, String material, List<String> estampados) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donante donante = em.find(Donante.class, idDonante);
            Sala sala = em.find(Sala.class, idSala);
            Calcetin calcetin = new Calcetin(color, talla, material);
            if (estampados != null) {
                calcetin.getEstampados().addAll(estampados);
            }
            donante.donar(calcetin);
            sala.exponer(calcetin);
            em.persist(calcetin);
            em.getTransaction().commit();
            return calcetin;
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }

    /**
     * Devuelve todos los calcetines de un color.
     *
     * @param color color a buscar
     * @return lista de calcetines de ese color (vacía si no hay ninguno)
     */
    public List<Calcetin> calcetinesDeColor(String color) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("Select c from Calcetin c where c.color= :color", Calcetin.class).
                    setParameter("color", color).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Devuelve los calcetines de una sala que todavía no tienen pareja.
     *
     * @param idSala id de la sala
     * @return lista de calcetines sin pareja en esa sala
     */
    public List<Calcetin> calcetinesSinPareja(long idSala) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("Select c from Calcetin c where c.sala.id = :idSala and c.pareja is null", Calcetin.class)
                    .setParameter("idSala", idSala).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Devuelve los donantes que viven en una ciudad.
     *
     * @param ciudad ciudad de residencia
     * @return lista de donantes de esa ciudad
     */
    public List<Donante> donantesDeCiudad(String ciudad) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("Select d from Donante d where d.direccion.ciudad=:ciudad", Donante.class).setParameter(
                    "ciudad", ciudad).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Cuenta cuántos calcetines hay en cada sala que tenga al menos uno.
     *
     * @return una lista de filas con dos elementos: [0] el nombre de la sala
     *         y [1] el número de calcetines Long)
     */
    public List<Object[]> calcetinesPorSala() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("Select c.sala.nombre, count(c) from Calcetin c group by c.sala.nombre", Object[].class).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Mueve un calcetín de una sala a otra, actualizando las listas de ambas salas.
     *
     * @param idCalcetin  id del calcetín a mover
     * @param idSalaNueva id de la sala de destino
     */
    public void cambiarDeSala(long idCalcetin, long idSalaNueva) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Calcetin c = em.find(Calcetin.class, idCalcetin);
            Sala nueva = em.find(Sala.class, idSalaNueva);
            if (c.getSala() != null) {
                c.getSala().getCalcetines().remove(c);
            }
            nueva.exponer(c);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }

    /**
     * Borra un calcetín del museo. Antes de borrarlo lo quita de la lista de su
     * donante y de su sala; si tenía pareja, deja a la pareja sin pareja.
     *
     * @param idCalcetin id del calcetín a retirar
     */
    public void retirar(long idCalcetin) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Calcetin c = em.find(Calcetin.class, idCalcetin);
            if (c.getDonante() != null) {
                c.getDonante().getCalcetines().remove(c);
            }
            if (c.getSala() != null) {
                c.getSala().getCalcetines().remove(c);
            }
            c.desamparejar();
            em.remove(c);
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }

    /**
     * Reúne dos calcetines en la Sala de Reunificaciones si encajan.
     *
     * <p>Comprueba que son distintos, del mismo color y de la misma talla, y que
     * ninguno de los dos tenga ya pareja. Si todo se cumple, los empareja y pasa
     * los dos a la Sala de Reunificaciones. Todo se hace en una sola transacción:
     * si algo falla, no se guarda nada.
     *
     * @param idCalcetin1 id del primer calcetín
     * @param idCalcetin2 id del segundo calcetín
     * @throws IllegalStateException si no se cumple alguna condición
     *         (mismo id, distinto color, distinta talla o ya tienen pareja)
     */
    public void reunificar(long idCalcetin1, long idCalcetin2) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Calcetin c1 = em.find(Calcetin.class, idCalcetin1);
            Calcetin c2 = em.find(Calcetin.class, idCalcetin2);
            if (c1.getId() == c2.getId()) {
                throw new IllegalStateException("No se pude reunir este mismo calcetin consigo mismo " + idCalcetin1 + ".");
            }
            if (!c1.getColor().equals(c2.getColor())) {
                throw new IllegalStateException(
                        "Colores distintos: " + c1.getColor() + " y " + c2.getColor());
            }
            if (c1.getTalla() != c2.getTalla()) {
                throw new IllegalStateException(
                        "Tallas distintas: " + c1.getTalla() + " y " + c2.getTalla());
            }
            if (c1.getPareja() != null || c2.getPareja() != null) {
                throw new IllegalStateException("Alguno de los 2 calcetines ya tiene pareja");
            }
            Sala reunificaciones = em.createQuery("select s from Sala s where s.nombre = :nombre", Sala.class)
                    .setParameter("nombre", "Sala de Reunificaciones").getSingleResult();
            c1.emparejarCon(c2);
            if (c1.getSala() != reunificaciones) {
                if (c1.getSala() != null) {
                    c1.getSala().getCalcetines().remove(c1);
                }
                reunificaciones.exponer(c1);
            }
            if (c2.getSala() != reunificaciones) {
                if (c2.getSala() != null) {
                    c2.getSala().getCalcetines().remove(c2);
                }
                reunificaciones.exponer(c2);
            }
            em.getTransaction().commit();
        } finally {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            em.close();
        }
    }
}
