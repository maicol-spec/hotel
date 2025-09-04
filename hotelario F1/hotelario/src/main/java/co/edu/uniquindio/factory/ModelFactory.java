package co.edu.uniquindio.factory;

import java.util.List;

import co.edu.uniquindio.builder.ClienteBuilder;
import co.edu.uniquindio.model.Cliente;
import co.edu.uniquindio.model.EmpresaHotel;
import co.edu.uniquindio.model.Habitacion;
import co.edu.uniquindio.model.Reserva;
import co.edu.uniquindio.model.Servicio;
import co.edu.uniquindio.model.ServicioDeHabitacion;
import co.edu.uniquindio.services.IEmpresaHotelServices;
import co.edu.uniquindio.services.IModelFactoryServices;

public class ModelFactory implements IModelFactoryServices {

    private static ModelFactory instance;
    private final IEmpresaHotelServices empresaHotel;

    private ModelFactory() {
        this.empresaHotel = new EmpresaHotel();
        inicializarDatos();
    }

    public static ModelFactory getInstance() {
        if (instance == null) {
            instance = new ModelFactory();
        }
        return instance;
    }

    private void inicializarDatos() {
        // ------------------- Clientes -------------------
        Cliente laura = new ClienteBuilder().nombre("Laura Gómez").dni("12345678").build();
        Cliente carlos = new ClienteBuilder().nombre("Carlos Pérez").dni("87654321").build();
        empresaHotel.agregarCliente(laura.getNombre(), laura.getDni());
        empresaHotel.agregarCliente(carlos.getNombre(), carlos.getDni());

        // ------------------- Habitaciones -------------------
        empresaHotel.agregarHabitacion(new Habitacion(101, "SIMPLE", 150_000));
        empresaHotel.agregarHabitacion(new Habitacion(202, "DOBLE", 220_000));
        empresaHotel.agregarHabitacion(new Habitacion(303, "SUITE", 400_000));

        // ------------------- Reservas -------------------
        Habitacion hab101 = empresaHotel.obtenerHabitacion(101);
        empresaHotel.agregarReserva(new Reserva("R-001", "2025-09-01", "2025-09-05", laura, hab101));

        Habitacion hab202 = empresaHotel.obtenerHabitacion(202);
        empresaHotel.agregarReserva(new Reserva("R-002", "2025-09-10", "2025-09-12", carlos, hab202));

        // ------------------- Servicios de habitación -------------------
        empresaHotel.agregarServicioHabitacion(new ServicioDeHabitacion("SH-01", 120_000.0, "Cena Romántica", "19:00", hab101));
        empresaHotel.agregarServicioHabitacion(new ServicioDeHabitacion("SH-02", 60_000.0, "Desayuno Deluxe", "08:00", hab202));
    }

    // ------------------- Métodos personalizados -------------------
    @Override
    public List<Cliente> obtenerClientesPorFecha(String fecha) {
        return empresaHotel.obtenerClientesPorFecha(fecha);
    }

    @Override
    public List<Reserva> buscarReservasPorCliente(String dniCliente) {
        return ((EmpresaHotel) empresaHotel).buscarReservasPorCliente(dniCliente);
    }

    @Override
    public List<String> generarReporteOcupacion() {
        return ((EmpresaHotel) empresaHotel).generarReporteOcupacion();
    }

    // ------------------- CRUD Cliente -------------------
    @Override
    public boolean agregarCliente(Cliente cliente) {
        return empresaHotel.agregarCliente(cliente.getNombre(), cliente.getDni());
    }

    @Override
    public Cliente obtenerCliente(String dni) {
        return empresaHotel.obtenerCliente(dni);
    }

    @Override
    public boolean actualizarCliente(Cliente cliente) {
        Cliente existente = empresaHotel.obtenerCliente(cliente.getDni());
        if (existente != null) {
            return empresaHotel.actualizarCliente(existente.getDni(), cliente.getNombre(), cliente.getDni());
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(String dni) {
        return empresaHotel.eliminarCliente(dni);
    }

    @Override
    public List<Cliente> listarClientes() {
        return empresaHotel.listarClientes();
    }

    // ------------------- CRUD Habitaciones -------------------
    @Override
    public boolean agregarHabitacion(Habitacion habitacion) {
        return empresaHotel.agregarHabitacion(habitacion);
    }

    @Override
    public Habitacion obtenerHabitacion(int numero) {
        return empresaHotel.obtenerHabitacion(numero);
    }

    @Override
    public boolean actualizarHabitacion(Habitacion habitacion) {
        return empresaHotel.actualizarHabitacion(habitacion);
    }

    @Override
    public boolean eliminarHabitacion(int numero) {
        return empresaHotel.eliminarHabitacion(numero);
    }

    @Override
    public List<Habitacion> listarHabitaciones() {
        return empresaHotel.listarHabitaciones();
    }

    // ------------------- CRUD Reservas -------------------
    @Override
    public boolean agregarReserva(Reserva reserva) {
        return empresaHotel.agregarReserva(reserva);
    }

    @Override
    public Reserva obtenerReserva(String codigo) {
        return empresaHotel.obtenerReserva(codigo);
    }

    @Override
    public boolean actualizarReserva(Reserva reserva) {
        return empresaHotel.actualizarReserva(reserva);
    }

    @Override
    public boolean eliminarReserva(Reserva reserva) {
        return empresaHotel.eliminarReserva(reserva);
    }

    @Override
    public List<Reserva> listarReservas() {
        return empresaHotel.listarReservas();
    }

    // ------------------- CRUD Servicios de habitación -------------------
    @Override
    public boolean agregarServicioDeHabitacion(ServicioDeHabitacion servicio) {
        return empresaHotel.agregarServicioHabitacion(servicio);
    }

    @Override
    public ServicioDeHabitacion obtenerServicioDeHabitacion(String id) {
        return empresaHotel.obtenerServicioHabitacion(id);
    }

    @Override
    public boolean actualizarServicioDeHabitacion(ServicioDeHabitacion servicio) {
        return empresaHotel.actualizarServicioHabitacion(servicio);
    }

    @Override
    public boolean eliminarServicioDeHabitacion(String id) {
        return empresaHotel.eliminarServicioHabitacion(id);
    }

    @Override
    public List<ServicioDeHabitacion> listarServiciosDeHabitacion() {
        return empresaHotel.listarServiciosDeHabitacion();
    }

    // ------------------- Servicios generales -------------------
    @Override
    public boolean agregarServicio(Servicio servicio, Habitacion habitacion) {
        return ((EmpresaHotel) empresaHotel).agregarServicio(servicio, habitacion);
    }

    @Override
    public List<Servicio> listarServicios() {
        return ((EmpresaHotel) empresaHotel).listarServicios();
    }
}



