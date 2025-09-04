package co.edu.uniquindio.model;

import java.util.ArrayList;
import java.util.List;

public class Habitacion {
    private int numero;
    private String tipo; // simple, doble, suite
    private double precio;
    private List<Servicio> servicios;

    public Habitacion(int numero, String tipo, double precio) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.servicios = new ArrayList<>();
    }

    public void agregarServicio(Servicio servicio) {
        servicios.add(servicio);
    }

    public List<Servicio> getServicios() {
        return servicios;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setServicios(List<Servicio> servicios) {
        this.servicios = servicios;
    }  

    @Override
    public String toString() {
        String servs = "";
        for (Servicio s : servicios) {
            servs += s.getNombre() + " ";
        }
        return "Habitación " + numero + " (" + tipo + "), Precio: " + precio + ", Servicios: " + servs;
    }

}
