package co.edu.uniquindio.services;
import java.util.List;

import co.edu.uniquindio.model.Cliente;
import co.edu.uniquindio.model.Habitacion;
import co.edu.uniquindio.model.Reserva;
import co.edu.uniquindio.model.Servicio;
import co.edu.uniquindio.model.ServicioDeHabitacion;

public interface IModelFactoryServices {

    // ------------------- Clientes -------------------
    boolean agregarCliente(Cliente cliente);
    Cliente obtenerCliente(String dni);
    boolean actualizarCliente(Cliente cliente);
    boolean eliminarCliente(String dni);
    List<Cliente> listarClientes();

    // ------------------- Habitaciones -------------------
    boolean agregarHabitacion(Habitacion habitacion);
    Habitacion obtenerHabitacion(int numero);
    boolean actualizarHabitacion(Habitacion habitacion);
    boolean eliminarHabitacion(int numero);
    List<Habitacion> listarHabitaciones();

    // ------------------- Reservas -------------------
    boolean agregarReserva(Reserva reserva);
    Reserva obtenerReserva(String codigo);
    boolean actualizarReserva(Reserva reserva);
    boolean eliminarReserva(Reserva reserva);
    List<Reserva> listarReservas();

    // ------------------- Servicios de habitación -------------------
    boolean agregarServicioDeHabitacion(ServicioDeHabitacion servicio);
    ServicioDeHabitacion obtenerServicioDeHabitacion(String id);
    boolean actualizarServicioDeHabitacion(ServicioDeHabitacion servicio);
    boolean eliminarServicioDeHabitacion(String id);
    List<ServicioDeHabitacion> listarServiciosDeHabitacion();

    List<String> generarReporteOcupacion();
    List<Reserva> buscarReservasPorCliente(String dniCliente);
    List<Cliente> obtenerClientesPorFecha(String fecha);

    boolean agregarServicio(Servicio servicio, Habitacion habitacion);
    List<Servicio> listarServicios();
}
