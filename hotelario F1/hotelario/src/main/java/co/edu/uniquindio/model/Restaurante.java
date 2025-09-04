package co.edu.uniquindio.model;

public class Restaurante extends Servicio {

    public Restaurante(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void consumir() {
        System.out.println("Degustando comida en el restaurante: " + nombre);
    }
}
