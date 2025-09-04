package co.edu.uniquindio.services;

import java.util.List;

import co.edu.uniquindio.model.Cliente;
import co.edu.uniquindio.model.Habitacion;
import co.edu.uniquindio.model.Reserva;
import co.edu.uniquindio.model.Servicio;
import co.edu.uniquindio.model.ServicioDeHabitacion;

public interface IEmpresaHotelServices {

    // ------------------- MÉTODOS PERSONALIZADOS -------------------
    List<Cliente> obtenerClientesPorFecha(String fecha);
    List<Reserva> buscarReservasPorCliente(String dniCliente);
    List<String> generarReporteOcupacion();

    // ------------------- CRUD Cliente -------------------
    boolean agregarCliente(String nombre, String dni);
    Cliente obtenerCliente(String dni);
    boolean actualizarCliente(String dniActual, String nuevoNombre, String nuevoDni);
    boolean eliminarCliente(String dni);
    List<Cliente> listarClientes();

    // ------------------- CRUD Habitacion -------------------
    boolean agregarHabitacion(Habitacion habitacion);
    Habitacion obtenerHabitacion(int numero);
    boolean eliminarHabitacion(int numero);
    boolean actualizarHabitacion(Habitacion habitacion);
    List<Habitacion> listarHabitaciones();

    // ------------------- CRUD Reserva -------------------
    boolean agregarReserva(Reserva reserva);
    Reserva obtenerReserva(String codigo);
    boolean eliminarReserva(Reserva reserva);
    boolean actualizarReserva(Reserva reserva);
    List<Reserva> listarReservas();

    // ------------------- CRUD ServicioDeHabitacion -------------------
    boolean agregarServicioHabitacion(ServicioDeHabitacion servicio);
    ServicioDeHabitacion obtenerServicioHabitacion(String nombre);
    boolean eliminarServicioHabitacion(String nombre);
    boolean actualizarServicioHabitacion(ServicioDeHabitacion servicio);
    List<ServicioDeHabitacion> listarServiciosDeHabitacion();

    boolean agregarServicio(Servicio servicio, Habitacion habitacion);
    List<Servicio> listarServicios();
}
