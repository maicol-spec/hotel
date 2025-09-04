package co.edu.uniquindio.model;

public class Reserva {

    private String codigo;
    private String fechaEntrada;
    private String fechaSalida;
    private Cliente cliente;
    private Habitacion habitacion;

    public Reserva(String codigo, String fechaEntrada, String fechaSalida, Cliente cliente, Habitacion habitacion) {
        this.codigo = codigo;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.cliente = cliente;
        this.habitacion = habitacion;
    }

    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setFechaEntrada(String fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }
    

    @Override
    public String toString() {
        return "Reserva: " + codigo +
                "\nCliente: " + (cliente != null ? cliente.getNombre() : "N/A") +
                "\nHabitación: " + (habitacion != null ? habitacion.getNumero() : "N/A") +
                "\nFecha Entrada: " + fechaEntrada +
                "\nFecha Salida: " + fechaSalida + "\n";
    }
}
