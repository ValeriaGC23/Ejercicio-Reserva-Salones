import Exceptions.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaReservas sistema = new SistemaReservas();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Menú Sistema de Reserva de Salones ---");
            System.out.println("1. Registrar salón");
            System.out.println("2. Registrar profesor");
            System.out.println("3. Crear reserva");
            System.out.println("4. Cancelar reserva");
            System.out.println("5. Listar reservas por fecha");
            System.out.println("6. Mostrar salones disponibles");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String op = sc.nextLine().trim();

            if (op.equals("0")) {
                System.out.println("Hasta luego.");
                break;
            }

            try {
                switch (op) {
                    case "1" -> {
                        System.out.print("Código del salón: ");
                        String codigo = sc.nextLine().trim();
                        System.out.print("Capacidad: ");
                        int capacidad = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Ubicación: ");
                        String ubicacion = sc.nextLine().trim();
                        sistema.registrarSalon(codigo, capacidad, ubicacion);
                        System.out.println("Salón registrado correctamente.");
                    }
                    case "2" -> {
                        System.out.print("ID del profesor: ");
                        String id = sc.nextLine().trim();
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("Correo: ");
                        String correo = sc.nextLine().trim();
                        sistema.registrarProfesor(id, nombre, correo);
                        System.out.println("Profesor registrado correctamente.");
                    }
                    case "3" -> {
                        System.out.print("Fecha (YYYY-MM-DD): ");
                        String fecha = sc.nextLine().trim();
                        System.out.print("Hora inicio (7-20): ");
                        int horaInicio = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Hora fin (7-20): ");
                        int horaFin = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Número de asistentes: ");
                        int asistentes = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Código del salón: ");
                        String codigoSalon = sc.nextLine().trim();
                        System.out.print("ID del profesor: ");
                        String idProfesor = sc.nextLine().trim();
                        int idReserva = sistema.crearReserva(fecha, horaInicio, horaFin, asistentes, codigoSalon, idProfesor);
                        System.out.println("Reserva creada correctamente. ID de reserva: " + idReserva);
                    }
                    case "4" -> {
                        System.out.print("ID de la reserva a cancelar: ");
                        int idReserva = Integer.parseInt(sc.nextLine().trim());
                        sistema.cancelarReserva(idReserva);
                        System.out.println("Reserva cancelada correctamente.");
                    }
                    case "5" -> {
                        System.out.print("Fecha (YYYY-MM-DD): ");
                        String fecha = sc.nextLine().trim();
                        System.out.println("Reservas para " + fecha + ":");
                        sistema.listarReservasPorFecha(fecha);
                    }
                    case "6" -> {
                        System.out.print("Fecha (YYYY-MM-DD): ");
                        String fecha = sc.nextLine().trim();
                        System.out.print("Hora inicio (7-20): ");
                        int horaInicio = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Hora fin (7-20): ");
                        int horaFin = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Salones disponibles:");
                        sistema.mostrarSalonesDisponibles(fecha, horaInicio, horaFin);
                    }
                    default -> System.out.println("Opción no válida.");
                }
            } catch (ReservaException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: valor numérico inválido.");
            }
        }
        sc.close();
    }
}
