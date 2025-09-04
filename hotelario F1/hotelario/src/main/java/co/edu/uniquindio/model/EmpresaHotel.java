package co.edu.uniquindio.model;

import java.util.ArrayList;
import java.util.List;

import co.edu.uniquindio.builder.ClienteBuilder;
import co.edu.uniquindio.services.IEmpresaHotelServices;

public class EmpresaHotel implements IEmpresaHotelServices {

    private List<Cliente> listaClientes;
    private List<Habitacion> listaHabitaciones;
    private List<Reserva> listaReservas;
    private List<ServicioDeHabitacion> listaServiciosHabitacion;
    private List<Servicio> listaServicios; // incluir todos los servicios


    public EmpresaHotel() {
        listaClientes = new ArrayList<>();
        listaHabitaciones = new ArrayList<>();
        listaReservas = new ArrayList<>();
        listaServiciosHabitacion = new ArrayList<>();
         listaClientes = new ArrayList<>();
        listaHabitaciones = new ArrayList<>();
        listaReservas = new ArrayList<>();
        listaServicios = new ArrayList<>();
    }

    // ------------------- MÉTODOS PERSONALIZADOS -------------------

    @Override
    public List<Cliente> obtenerClientesPorFecha(String fecha) {
        List<Cliente> clientesHospedados = new ArrayList<>();

        for (Reserva reserva : listaReservas) {
            String entrada = reserva.getFechaEntrada();
            String salida = reserva.getFechaSalida();

            if (fecha.compareTo(entrada) >= 0 && fecha.compareTo(salida) <= 0) {
                Cliente cliente = reserva.getCliente();
                if (!clientesHospedados.contains(cliente)) {
                    clientesHospedados.add(cliente);
                }
            }
        }
        return clientesHospedados;
    }

    public List<Reserva> buscarReservasPorCliente(String dniCliente) {
        List<Reserva> reservasCliente = new ArrayList<>();
        for (Reserva reserva : listaReservas) {
            if (reserva.getCliente().getDni().equals(dniCliente)) {
                reservasCliente.add(reserva);
            }
        }
        return reservasCliente;
    }

    @Override
    public List<String> generarReporteOcupacion() {
        List<String> reporte = new ArrayList<>();
        for (Habitacion habitacion : listaHabitaciones) {
            boolean ocupada = listaReservas.stream()
                    .anyMatch(r -> r.getHabitacion().getNumero() == habitacion.getNumero());
            reporte.add("Habitación " + habitacion.getNumero() + " está " + (ocupada ? "OCUPADA" : "LIBRE"));
        }
        return reporte;
    }

    // ------------------- CRUD Cliente -------------------
    @Override
    public boolean agregarCliente(String nombre, String dni) {
        if (obtenerCliente(dni) == null) {
            // Se crea el cliente usando el Builder
            Cliente cliente = new ClienteBuilder()
                    .nombre(nombre)
                    .dni(dni)
                    .build();
            listaClientes.add(cliente);
            return true;
        }
        return false;
    }


    @Override
    public Cliente obtenerCliente(String dni) {
        return listaClientes.stream()
                .filter(c -> c.getDni().equals(dni))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean actualizarCliente(String dniActual, String nuevoNombre, String nuevoDni) {
        Cliente cliente = obtenerCliente(dniActual);
        if (cliente != null) {
            cliente.setNombre(nuevoNombre);
            cliente.setDni(nuevoDni);
            return true;
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(String dni) {
        Cliente cliente = obtenerCliente(dni);
        if (cliente != null) {
            return listaClientes.remove(cliente);
        }
        return false;
    }

    @Override
    public List<Cliente> listarClientes() {
        return new ArrayList<>(listaClientes);
    }

    // ------------------- CRUD Habitacion -------------------
    @Override
    public boolean agregarHabitacion(Habitacion habitacion) {
        if (obtenerHabitacion(habitacion.getNumero()) == null) {
            listaHabitaciones.add(habitacion);
            return true;
        }
        return false;
    }

    @Override
    public Habitacion obtenerHabitacion(int numero) {
        return listaHabitaciones.stream()
                .filter(h -> h.getNumero() == numero)
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean eliminarHabitacion(int numero) {
        return listaHabitaciones.removeIf(h -> h.getNumero() == numero);
    }

    @Override
    public boolean actualizarHabitacion(Habitacion habitacion) {
        Habitacion existente = obtenerHabitacion(habitacion.getNumero());
        if (existente != null) {
            existente.setTipo(habitacion.getTipo());
            existente.setPrecio(habitacion.getPrecio());
            return true;
        }
        return false;
    }

    @Override
    public List<Habitacion> listarHabitaciones() {
        return new ArrayList<>(listaHabitaciones);
    }

    // ------------------- CRUD Reserva -------------------
    @Override
    public boolean agregarReserva(Reserva reserva) {
        if (reserva != null && reserva.getCodigo() != null && !reserva.getCodigo().isEmpty()) {
            if (obtenerReserva(reserva.getCodigo()) == null) {
                listaReservas.add(reserva);
                if (reserva.getCliente() != null) {
                    reserva.getCliente().agregarReserva(reserva);
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public Reserva obtenerReserva(String codigo) {
        return listaReservas.stream()
                .filter(r -> r.getCodigo().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean eliminarReserva(Reserva reserva) {
        if (listaReservas.contains(reserva)) {
            listaReservas.remove(reserva);
            if (reserva.getCliente() != null) {
                reserva.getCliente().getReservasActivas().remove(reserva);
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean actualizarReserva(Reserva reserva) {
        Reserva existente = obtenerReserva(reserva.getCodigo());
        if (existente != null) {
            existente.setFechaEntrada(reserva.getFechaEntrada());
            existente.setFechaSalida(reserva.getFechaSalida());
            existente.setCliente(reserva.getCliente());
            existente.setHabitacion(reserva.getHabitacion());
            return true;
        }
        return false;
    }

    @Override
    public List<Reserva> listarReservas() {
        return new ArrayList<>(listaReservas);
    }

    // ------------------- CRUD ServicioDeHabitacion -------------------
    @Override
    public boolean agregarServicioHabitacion(ServicioDeHabitacion servicio) {
        if (obtenerServicioHabitacion(servicio.getNombre()) == null) {
            listaServiciosHabitacion.add(servicio);
            return true;
        }
        return false;
    }

    @Override
    public ServicioDeHabitacion obtenerServicioHabitacion(String nombre) {
        return listaServiciosHabitacion.stream()
                .filter(s -> s.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean eliminarServicioHabitacion(String nombre) {
        return listaServiciosHabitacion.removeIf(s -> s.getNombre().equals(nombre));
    }

    @Override
    public boolean actualizarServicioHabitacion(ServicioDeHabitacion servicio) {
        ServicioDeHabitacion existente = obtenerServicioHabitacion(servicio.getNombre());
        if (existente != null) {
            existente.setPrecio(servicio.getPrecio());
            existente.setDetallePedido(servicio.getDetallePedido());
            existente.setHoraEntrega(servicio.getHoraEntrega());
            existente.setHabitacion(servicio.getHabitacion());
            return true;
        }
        return false;
    }

    @Override
    public List<ServicioDeHabitacion> listarServiciosDeHabitacion() {
        return new ArrayList<>(listaServiciosHabitacion);
    }


    public boolean agregarServicio(Servicio servicio, Habitacion habitacion) {
        if (servicio != null && habitacion != null) {
            listaServicios.add(servicio);     // registro centralizado
            habitacion.agregarServicio(servicio); // también en la habitación
            return true;
        }
        return false;
    }

    public List<Servicio> listarServicios() {
        return new ArrayList<>(listaServicios);
    }

    public boolean eliminarServicio(Servicio servicio) {
        if (servicio != null) {
            listaServicios.remove(servicio);
            return true;
        }
        return false;
    }
}

