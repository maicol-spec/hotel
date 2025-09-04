package co.edu.uniquindio.builder;

import java.util.ArrayList;
import java.util.List;

import co.edu.uniquindio.model.Cliente;
import co.edu.uniquindio.model.Reserva;

public class ClienteBuilder {

    private String nombre;
    private String dni;
    private List<Reserva> reservas = new ArrayList<>();

    public ClienteBuilder nombre(String nombre){
        this.nombre = nombre;
        return this;
    }

    public ClienteBuilder dni(String dni){
        this.dni = dni;
        return this;
    }

    public ClienteBuilder agregarReserva(Reserva reserva){
        reservas.add(reserva);
        return this;
    }

    public Cliente build(){
        Cliente cliente = new Cliente(nombre, dni);
        for (Reserva reserva : reservas) {
            cliente.agregarReserva(reserva);
        }
        return cliente;
    }
}
