package co.edu.udec.poo.stiven.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

public class LocalVotacion {
    private String nombre;
    private String ubicacion;
    private Comuna comuna;
    private List<MesaVotacion> mesas = new ArrayList<>();

    public LocalVotacion(String nombre, String ubicacion, Comuna comuna) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.comuna = comuna;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public Comuna getComuna() { return comuna; }
    public List<MesaVotacion> getMesas() { return mesas; }

    @Override
    public String toString() {
        return "Local: " + nombre + " (" + ubicacion + ") | Comuna: " + comuna.getNombre();
    }
}
