package co.edu.uniquindio.model;

public class ServicioDeHabitacion extends Servicio {
    private String detallePedido;
    private String horaEntrega;
    private Habitacion habitacion;  

    public ServicioDeHabitacion(String nombre, double precio, String detallePedido, String horaEntrega, Habitacion habitacion) {
        super(nombre, precio);
        this.detallePedido = detallePedido;
        this.horaEntrega = horaEntrega;
        this.habitacion = habitacion;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }


    

    public String getDetallePedido() {
        return detallePedido;
    }

    public void setDetallePedido(String detallePedido) {
        this.detallePedido = detallePedido;
    }

    public String getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(String horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    @Override
    public void consumir() {
        System.out.println("Consumiendo servicio de habitación: " + detallePedido 
            + " a las " + horaEntrega 
            + " en la habitación " + habitacion.getNumero());
    }
}
