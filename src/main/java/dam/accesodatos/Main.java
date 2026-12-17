package dam.accesodatos;

import java.util.List;

/**
 * Programa principal del Museo del Calcetín Desparejado.
 * Crea salas, donantes y calcetines, y demuestra las operaciones
 * de consulta, cambio de sala, retirada y reunificación.
 * Siempre cierra el museo en un bloque finally.
 */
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

            Calcetin cRojo = museo.donar(alba.getId(), principal.getId(), "rojo", 39, "algodon", List.of("rayas"));

            Calcetin cRojo2 = museo.donar(alba.getId(), principal.getId(), "rojo", 39, "lunares", List.of());

            museo.donar(alba.getId(), principal.getId(), "rojo", 39, "lunares", List.of());
            Calcetin cAzul = museo.donar(alba.getId(), principal.getId(), "azul", 41, "algodon", List.of("liso", "rayas"));
            Calcetin cAzul2 = museo.donar(alberto.getId(), principal.getId(), "azul", 41, "lana", List.of());
            Calcetin cVerde = museo.donar(alberto.getId(), principal.getId(), "verde", 42, "algodon", List.of("estrellas"));
            museo.donar(alba.getId(), principal.getId(), "verde", 42, "lana", List.of("lunares"));
            museo.donar(alberto.getId(), principal.getId(), "azul", 41, "lana", List.of());
            museo.donar(alberto.getId(), principal.getId(), "verde", 42, "algodon", List.of("estrellas"));
            museo.donar(alba.getId(), principal.getId(), "verde", 42, "lana", List.of("lunares"));

            List<Object[]> porSala=museo.calcetinesPorSala();
            System.out.println("Calcetines por sala");

            for(Object[] fila: porSala){
                String nombreSala=(String) fila[0];
                long totalCalcetines=(Long)fila[1];

                System.out.println(" -"+ nombreSala+ ": "+ totalCalcetines+ " calcetines");
            }


            museo.cambiarDeSala(cRojo.getId(), reunificaciones.getId());
            museo.retirar(cAzul.getId());


            System.out.println(" [INFO] Calcetines por sala tras cambiar y retirar:");
            for (Object[] fila : museo.calcetinesPorSala()) {
                System.out.println("- " + fila[0] + ": " + fila[1] + " calcetines");
            }

            try {
                museo.reunificar(cRojo.getId(), cRojo2.getId());
                System.out.println("  Reunificados: calcetines "
                        + cRojo.getId() + " y " + cRojo2.getId());
            } catch (IllegalStateException e) {
                System.out.println(" Error.  No se pudo reunificar: " + e.getMessage());
            }

            try {
                museo.reunificar(cVerde.getId(), cAzul2.getId());
                System.out.println(" Reunificados: calcetines "
                        + cVerde.getId() + " y " + cAzul2.getId());
            } catch (IllegalStateException e) {
                System.out.println("\n[ERROR] No se pudo reunificar: " + e.getMessage());
            }

            System.out.println(" Calcetines por sala al final:");
            for (Object[] fila : museo.calcetinesPorSala()) {
                System.out.println("- " + fila[0] + ": " + fila[1] + " calcetines");
            }


        } finally {

            if (museo != null) {
                museo.cerrar();
                System.out.println("Conexión cerrada.");
            }
        }
    }
}
