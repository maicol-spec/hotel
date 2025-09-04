package co.edu.uniquindio.poo;

import javax.swing.*;

import co.edu.uniquindio.builder.ClienteBuilder;
import co.edu.uniquindio.factory.ModelFactory;
import co.edu.uniquindio.model.Cliente;
import co.edu.uniquindio.model.Habitacion;
import co.edu.uniquindio.model.Limpieza;
import co.edu.uniquindio.model.Reserva;
import co.edu.uniquindio.model.Restaurante;
import co.edu.uniquindio.model.ServicioDeHabitacion;
import co.edu.uniquindio.model.Spa;

import java.util.List;

public class Main {
    private static final ModelFactory model = ModelFactory.getInstance();

    public static void main(String[] args) {
        while (true) {
            String opcion = JOptionPane.showInputDialog(
                    "=== MENÚ PRINCIPAL ===\n" +
                            "1. Gestión de Clientes\n" +
                            "2. Gestión de Habitaciones\n" +
                            "3. Gestión de Reservas\n" +
                            "4. Gestión de Servicios\n" +
                            "5. Salir");

            if (opcion == null || opcion.equals("5")) break;

            switch (opcion) {
                case "1" -> menuClientes();
                case "2" -> menuHabitaciones();
                case "3" -> menuReservas();
                case "4" -> menuServicios();
                default -> JOptionPane.showMessageDialog(null, "Opción inválida. Por favor, elija una opción válida.");
            }
        }
    }

    
    private static void menuClientes() {
        String opcion = JOptionPane.showInputDialog(
                "=== MENÚ CLIENTES ===\n" +
                        "1. Agregar nuevo cliente\n" +
                        "2. Buscar cliente por DNI\n" +
                        "3. Actualizar información de cliente\n" +
                        "4. Eliminar cliente\n" +
                        "5. Listar todos los clientes\n" +
                        "6. Volver al menú principal");

        if (opcion == null || opcion.equals("6")) return;

        switch (opcion) {
            case "1" -> {
                String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre completo del cliente:");
                String dniCliente = JOptionPane.showInputDialog("Ingrese el DNI del cliente:");
                Cliente nuevoCliente = new ClienteBuilder()
                        .nombre(nombreCliente)
                        .dni(dniCliente)
                        .build();

                model.agregarCliente(nuevoCliente);
                JOptionPane.showMessageDialog(null, "Cliente agregado correctamente.");
            }
            case "2" -> {
                String dniCliente = JOptionPane.showInputDialog("Ingrese el DNI del cliente a buscar:");
                Cliente clienteBuscado = model.obtenerCliente(dniCliente);
                JOptionPane.showMessageDialog(null, clienteBuscado != null ? clienteBuscado : "Cliente no encontrado.");
            }
            case "3" -> {
                String dniCliente = JOptionPane.showInputDialog("Ingrese el DNI del cliente que desea actualizar:");
                Cliente clienteActualizar = model.obtenerCliente(dniCliente);
                if (clienteActualizar != null) {
                    String nuevoNombreCliente = JOptionPane.showInputDialog("Ingrese el nuevo nombre del cliente:", clienteActualizar.getNombre());
                    clienteActualizar.setNombre(nuevoNombreCliente);
                    model.actualizarCliente(clienteActualizar);
                    JOptionPane.showMessageDialog(null, "Información del cliente actualizada correctamente.");
                } else {
                    JOptionPane.showMessageDialog(null, "Cliente no encontrado.");
                }
            }
            case "4" -> {
                String dniCliente = JOptionPane.showInputDialog("Ingrese el DNI del cliente a eliminar:");
                model.eliminarCliente(dniCliente);
                JOptionPane.showMessageDialog(null, "Cliente eliminado si existía.");
            }
            case "5" -> {
                List<Cliente> listaClientes = model.listarClientes();
                StringBuilder mensajeClientes = new StringBuilder();
                for (Cliente cliente : listaClientes) mensajeClientes.append(cliente).append("\n");
                JOptionPane.showMessageDialog(null, mensajeClientes.length() > 0 ? mensajeClientes : "No hay clientes registrados.");
            }
            default -> JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
        }
    }

    // =================== HABITACIONES ===================
    private static void menuHabitaciones() {
        String opcion = JOptionPane.showInputDialog(
                "=== MENÚ HABITACIONES ===\n" +
                        "1. Agregar nueva habitación\n" +
                        "2. Buscar habitación por número\n" +
                        "3. Actualizar información de habitación\n" +
                        "4. Eliminar habitación\n" +
                        "5. Listar todas las habitaciones\n" +
                        "6. Volver al menú principal");

        if (opcion == null || opcion.equals("6")) return;

        switch (opcion) {
            case "1" -> {
                int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de la habitación:"));
                String tipoHabitacion = JOptionPane.showInputDialog("Ingrese el tipo de habitación (Ej: Simple, Doble, Suite):");
                double precioHabitacion = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio por noche:"));
                Habitacion nuevaHabitacion = new Habitacion(numeroHabitacion, tipoHabitacion, precioHabitacion);
                model.agregarHabitacion(nuevaHabitacion);
                JOptionPane.showMessageDialog(null, "Habitación agregada correctamente.");
            }
            case "2" -> {
                int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de la habitación a buscar:"));
                Habitacion habitacionBuscada = model.obtenerHabitacion(numeroHabitacion);
                JOptionPane.showMessageDialog(null, habitacionBuscada != null ? habitacionBuscada : "Habitación no encontrada.");
            }
            case "3" -> {
                int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de habitación a actualizar:"));
                Habitacion habitacionActualizar = model.obtenerHabitacion(numeroHabitacion);
                if (habitacionActualizar != null) {
                    String nuevoTipoHabitacion = JOptionPane.showInputDialog("Ingrese el nuevo tipo de habitación:", habitacionActualizar.getTipo());
                    double nuevoPrecioHabitacion = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el nuevo precio por noche:", habitacionActualizar.getPrecio()));
                    habitacionActualizar.setTipo(nuevoTipoHabitacion);
                    habitacionActualizar.setPrecio(nuevoPrecioHabitacion);
                    model.actualizarHabitacion(habitacionActualizar);
                    JOptionPane.showMessageDialog(null, "Información de la habitación actualizada correctamente.");
                } else {
                    JOptionPane.showMessageDialog(null, "Habitación no encontrada.");
                }
            }
            case "4" -> {
                int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de habitación a eliminar:"));
                Habitacion habitacionEliminar = model.obtenerHabitacion(numeroHabitacion);
                if (habitacionEliminar != null) model.eliminarHabitacion(numeroHabitacion);
                JOptionPane.showMessageDialog(null, "Habitación eliminada si existía.");
            }
            case "5" -> {
                List<Habitacion> listaHabitaciones = model.listarHabitaciones();
                StringBuilder mensajeHabitaciones = new StringBuilder();
                for (Habitacion habitacion : listaHabitaciones) mensajeHabitaciones.append(habitacion).append("\n");
                JOptionPane.showMessageDialog(null, mensajeHabitaciones.length() > 0 ? mensajeHabitaciones : "No hay habitaciones registradas.");
            }
            default -> JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
        }
    }

    // =================== RESERVAS ===================
    private static void menuReservas() {
        String opcion = JOptionPane.showInputDialog(
                "=== MENÚ RESERVAS ===\n" +
                        "1. Agregar nueva reserva\n" +
                        "2. Buscar reserva por código\n" +
                        "3. Actualizar reserva\n" +
                        "4. Eliminar reserva\n" +
                        "5. Listar todas las reservas\n" +
                        "6. Buscar reservas por DNI de cliente\n" +
                        "7. Reporte de ocupación del hotel\n" +
                        "8. Listar clientes hospedados por fecha\n" +
                        "9. Volver al menú principal");

        if (opcion == null || opcion.equals("9")) return;

        switch (opcion) {
            case "1" -> {
                String codigoReserva = JOptionPane.showInputDialog("Ingrese código único para la reserva:");
                String dniCliente = JOptionPane.showInputDialog("Ingrese DNI del cliente que realizará la reserva:");
                Cliente clienteReserva = model.obtenerCliente(dniCliente);
                if (clienteReserva == null) { JOptionPane.showMessageDialog(null, "Cliente no existe."); return; }

                int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de la habitación a reservar:"));
                Habitacion habitacionReserva = model.obtenerHabitacion(numeroHabitacion);
                if (habitacionReserva == null) { JOptionPane.showMessageDialog(null, "Habitación no encontrada."); return; }

                String fechaEntrada = JOptionPane.showInputDialog("Ingrese fecha de entrada (formato yyyy-mm-dd):");
                String fechaSalida = JOptionPane.showInputDialog("Ingrese fecha de salida (formato yyyy-mm-dd):");

                Reserva nuevaReserva = new Reserva(codigoReserva, fechaEntrada, fechaSalida, clienteReserva, habitacionReserva);
                model.agregarReserva(nuevaReserva);
                JOptionPane.showMessageDialog(null, "Reserva agregada correctamente.");
            }
            case "2" -> {
                String codigoReserva = JOptionPane.showInputDialog("Ingrese código de reserva a buscar:");
                Reserva reservaBuscada = model.obtenerReserva(codigoReserva);
                JOptionPane.showMessageDialog(null, reservaBuscada != null ? reservaBuscada : "Reserva no encontrada.");
            }
            case "3" -> {
                String codigoReserva = JOptionPane.showInputDialog("Ingrese código de reserva a actualizar:");
                Reserva reservaActualizar = model.obtenerReserva(codigoReserva);
                if (reservaActualizar != null) {
                    String nuevaFechaEntrada = JOptionPane.showInputDialog("Ingrese nueva fecha de entrada:", reservaActualizar.getFechaEntrada());
                    String nuevaFechaSalida = JOptionPane.showInputDialog("Ingrese nueva fecha de salida:", reservaActualizar.getFechaSalida());
                    reservaActualizar.setFechaEntrada(nuevaFechaEntrada);
                    reservaActualizar.setFechaSalida(nuevaFechaSalida);
                    model.actualizarReserva(reservaActualizar);
                    JOptionPane.showMessageDialog(null, "Reserva actualizada correctamente.");
                } else {
                    JOptionPane.showMessageDialog(null, "Reserva no encontrada.");
                }
            }
            case "4" -> {
                String codigoReserva = JOptionPane.showInputDialog("Ingrese código de reserva a eliminar:");
                Reserva reservaEliminar = model.obtenerReserva(codigoReserva);
                if (reservaEliminar != null) model.eliminarReserva(reservaEliminar);
                JOptionPane.showMessageDialog(null, "Reserva eliminada si existía.");
            }
            case "5" -> {
                List<Reserva> listaReservas = model.listarReservas();
                StringBuilder mensajeReservas = new StringBuilder();
                for (Reserva reserva : listaReservas) mensajeReservas.append(reserva).append("\n");
                JOptionPane.showMessageDialog(null, mensajeReservas.length() > 0 ? mensajeReservas : "No hay reservas registradas.");
            }
            case "6" -> {
                String dniCliente = JOptionPane.showInputDialog("Ingrese DNI del cliente para buscar sus reservas:");
                List<Reserva> reservasCliente = model.buscarReservasPorCliente(dniCliente);
                StringBuilder mensajeReservasCliente = new StringBuilder();
                for (Reserva reserva : reservasCliente) mensajeReservasCliente.append(reserva).append("\n");
                JOptionPane.showMessageDialog(null, mensajeReservasCliente.length() > 0 ? mensajeReservasCliente : "El cliente no tiene reservas registradas.");
            }
            case "7" -> {
                List<String> reporteOcupacion = model.generarReporteOcupacion();
                StringBuilder mensajeReporte = new StringBuilder();
                for (String linea : reporteOcupacion) mensajeReporte.append(linea).append("\n");
                JOptionPane.showMessageDialog(null, mensajeReporte.toString());
            }
            case "8" -> {
                String fechaConsulta = JOptionPane.showInputDialog("Ingrese la fecha para consultar clientes hospedados (yyyy-mm-dd):");
                List<Cliente> clientesPorFecha = model.obtenerClientesPorFecha(fechaConsulta);
                StringBuilder mensajeClientesPorFecha = new StringBuilder();
                for (Cliente cliente : clientesPorFecha)
                    mensajeClientesPorFecha.append(cliente.getNombre())
                            .append(" (DNI: ").append(cliente.getDni()).append(")\n");
                JOptionPane.showMessageDialog(null, mensajeClientesPorFecha.length() > 0 ? mensajeClientesPorFecha.toString() : "No hubo clientes hospedados en esa fecha.");
            }
            default -> JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
        }
    }

    // =================== SERVICIOS ===================
    private static void menuServicios() {
        String opcion = JOptionPane.showInputDialog(
                "=== MENÚ SERVICIOS ===\n" +
                        "1. Agregar servicio a habitación\n" +
                        "2. Agregar servicio de limpieza\n" +
                        "3. Agregar servicio SPA\n" +
                        "4. Agregar servicio de restaurante\n" +
                        "5. Volver al menú principal");

        if (opcion == null || opcion.equals("5")) return;

        switch (opcion) {
            case "1" -> agregarServicioHabitacion();
            case "2" -> agregarServicioLimpieza();
            case "3" -> agregarServicioSpa();
            case "4" -> agregarServicioRestaurante();
            default -> JOptionPane.showMessageDialog(null, "Opción inválida. Intente nuevamente.");
        }
    }

    private static void agregarServicioHabitacion() {
        String idServicio = JOptionPane.showInputDialog("Ingrese ID único del servicio:");
        String detalleServicio = JOptionPane.showInputDialog("Ingrese descripción del servicio:");
        double precioServicio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio del servicio:"));
        int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de habitación a la que se asignará el servicio:"));

        Habitacion habitacionDestino = model.obtenerHabitacion(numeroHabitacion);
        if (habitacionDestino == null) { JOptionPane.showMessageDialog(null, "Habitación no encontrada."); return; }

        ServicioDeHabitacion nuevoServicio = new ServicioDeHabitacion(idServicio, precioServicio, detalleServicio, "08:00", habitacionDestino);
        model.agregarServicio(nuevoServicio, habitacionDestino);
        JOptionPane.showMessageDialog(null, "Servicio de habitación agregado correctamente.");
    }

    private static void agregarServicioLimpieza() {
        int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de habitación para el servicio de limpieza:"));
        Habitacion habitacionDestino = model.obtenerHabitacion(numeroHabitacion);
        if (habitacionDestino == null) { JOptionPane.showMessageDialog(null, "Habitación no encontrada."); return; }

        String nombreServicio = JOptionPane.showInputDialog("Ingrese nombre del servicio de limpieza:");
        double precioServicio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio del servicio:"));
        Limpieza servicioLimpieza = new Limpieza(nombreServicio, precioServicio);

        model.agregarServicio(servicioLimpieza, habitacionDestino);
        JOptionPane.showMessageDialog(null, "Servicio de limpieza agregado correctamente.");
    }

    private static void agregarServicioSpa() {
        int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de habitación para el servicio SPA:"));
        Habitacion habitacionDestino = model.obtenerHabitacion(numeroHabitacion);
        if (habitacionDestino == null) { JOptionPane.showMessageDialog(null, "Habitación no encontrada."); return; }

        String nombreServicio = JOptionPane.showInputDialog("Ingrese nombre del servicio SPA:");
        double precioServicio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio del servicio:"));
        Spa servicioSpa = new Spa(nombreServicio, precioServicio);

        model.agregarServicio(servicioSpa, habitacionDestino);
        JOptionPane.showMessageDialog(null, "Servicio SPA agregado correctamente.");
    }

    private static void agregarServicioRestaurante() {
        int numeroHabitacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de habitación para el servicio de restaurante:"));
        Habitacion habitacionDestino = model.obtenerHabitacion(numeroHabitacion);
        if (habitacionDestino == null) { JOptionPane.showMessageDialog(null, "Habitación no encontrada."); return; }

        String nombreServicio = JOptionPane.showInputDialog("Ingrese nombre del servicio de restaurante:");
        double precioServicio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio del servicio:"));
        Restaurante servicioRestaurante = new Restaurante(nombreServicio, precioServicio);

        model.agregarServicio(servicioRestaurante, habitacionDestino);
        JOptionPane.showMessageDialog(null, "Servicio de restaurante agregado correctamente.");
    }
}
