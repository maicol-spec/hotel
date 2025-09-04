package co.edu.uniquindio.model;

public class Limpieza extends Servicio {

    public Limpieza(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void consumir() {
        System.out.println("Servicio de limpieza en proceso en: " + nombre);
    }
}
