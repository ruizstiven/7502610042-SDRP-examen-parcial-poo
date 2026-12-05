package co.edu.udec.poo.stiven.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Comuna {
    private String nombre;
    private List<LocalVotacion> locales = new ArrayList<>();
    private List<Candidato> candidatos = new ArrayList<>();

    public Comuna(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<LocalVotacion> getLocales() { return locales; }
    public List<Candidato> getCandidatos() { return candidatos; }

    @Override
    public String toString() {
        return "Comuna: " + nombre;
    }
}
