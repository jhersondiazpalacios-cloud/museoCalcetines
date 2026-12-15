package dam.accesodatos;

import java.util.List;

public class Main {


    public static void main(String[] args) {

        Museo museo = null;
        try {
            museo = new Museo("objectdb:museo.odb");
            System.out.println("Museo conectado correctamente.");

            Sala principal = museo.guardarSala("Sala Principal", 0);
            Sala reunificaciones = museo.guardarSala("Sala de Reunificaciones", 1);
           System.out.println("Sala 1,  id " + principal.getId()
                    + "," + principal.getNombre() + " planta" + principal.getPlanta());
            System.out.println("Sala 2, id " + reunificaciones.getId()
                    + "," + reunificaciones.getNombre() + " planta " + reunificaciones.getPlanta());

            Donante alberto=museo.guardarDonante("Juan alberto", "alberto@gmail.com",
                    new Direccion("Calle serrano 10", "Madrid", "2804"));

            Donante alba=museo.guardarDonante("Maria Isabel", "maria@gmail.com",
                    new Direccion("calle aguildera 17", "Barcelona", "2912"));

            museo.donar(alba.getId(), principal.getId(), "rojo", 39, "algodon", List.of("rayas"));
            museo.donar(alba.getId(), principal.getId(), "rojo", 39, "lunares", List.of());
            museo.donar(alba.getId(), principal.getId(), "azul", 41, "algodon", List.of("liso", "rayas"));
            museo.donar(alberto.getId(), principal.getId(), "azul", 41, "lana", List.of());
            museo.donar(alberto.getId(), principal.getId(), "verde", 42, "algodon", List.of("estrellas"));
            museo.donar(alba.getId(), principal.getId(), "verde", 42, "lana", List.of("lunares"));




        } finally {

            if (museo != null) {
                museo.cerrar();
                System.out.println("Conexión cerrada.");
            }
        }
    }
}
