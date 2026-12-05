package co.edu.udec.poo.stiven.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

public class PartidoPolitico {
    private String nombre;
    private List<Candidato> candidatos = new ArrayList<>();
    private List<Apoderado> apoderados = new ArrayList<>();

    public PartidoPolitico(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Candidato> getCandidatos() { return candidatos; }
    public List<Apoderado> getApoderados() { return apoderados; }

    @Override
    public String toString() {
        return "Partido Político: " + nombre;
    }
}
