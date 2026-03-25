/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.colecciones;

/**
 *
 * @author TheHacker
 */
import java.util.HashMap;
import java.util.Scanner;

public class EjercicioColecciones {

  public static void main(String[] args) {

    System.out.println("=========================================");
        System.out.println("      UNIVERSIDAD ESTATAL AMAZÓNICA      ");
        System.out.println("        REGISTRO DE NOTAS DE LOS         ");
        System.out.println("      ESTUDIANTES DEL 1er. SEMESTRE      ");
        System.out.println("  CARRERA TECNOLOGÍA DE LA INFORMACIÓN   ");
        System.out.println("=========================================");  
      
            
        HashMap<String, Double> estudiantes = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n------- MENÚ -------");
            System.out.println("1. Agregar estudiante ");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Buscar estudiante  ");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();

                    if (nombre.isEmpty()) {
                        System.out.println("El nombre no puede estar vacío");
                        break;
                    }

                    if (estudiantes.containsKey(nombre)) {
                        System.out.println("El estudiante ya está registrado");
                        break;
                    }

                    System.out.print("Ingrese la nota (0 - 10): ");
                    double nota = sc.nextDouble();

                    if (nota < 0 || nota > 10) {
                        System.out.println("Nota inválida");
                        break;
                    }

                    estudiantes.put(nombre, Math.round(nota * 100.0) / 100.0);
                    System.out.println("Estudiante agregado");
                    break;

                case 2:
                    if (estudiantes.isEmpty()) {
                        System.out.println("No hay estudiantes");
                    } else {
                        System.out.println("\nLista de estudiantes:");
                        for (String key : estudiantes.keySet()) {
                            System.out.println(key + ": " + estudiantes.get(key));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String buscar = sc.nextLine();

                    if (estudiantes.containsKey(buscar)) {
                        System.out.println(buscar + " tiene nota: " + estudiantes.get(buscar));
                    } else {
                        System.out.println("Estudiante no encontrado");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el nombre a eliminar: ");
                    String eliminar = sc.nextLine();

                    if (estudiantes.containsKey(eliminar)) {
                        estudiantes.remove(eliminar);
                        System.out.println("Estudiante eliminado");
                    } else {
                        System.out.println("No existe");
                    }
                    break;

                case 5:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}
