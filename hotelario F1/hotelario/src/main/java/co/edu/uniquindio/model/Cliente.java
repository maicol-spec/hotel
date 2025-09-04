package co.edu.uniquindio.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String dni;
    private List<Reserva> reservasActivas;

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.reservasActivas = new ArrayList<>();
    }

    public void agregarReserva(Reserva reserva) {
        reservasActivas.add(reserva);
    }

    public List<Reserva> getReservasActivas() {
        return reservasActivas;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    @Override
    public String toString() {
        String reservas = "";
        for (Reserva r : reservasActivas) {
            reservas += r.getCodigo() + " ";
        }
        return "Cliente: " + nombre + ", DNI: " + dni + ", Reservas: " + reservas;
    }

}

