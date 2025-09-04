package co.edu.uniquindio.model;

public class Spa extends Servicio {

    public Spa(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void consumir() {
        System.out.println("Disfrutando del servicio de Spa: " + nombre);
    }
}

