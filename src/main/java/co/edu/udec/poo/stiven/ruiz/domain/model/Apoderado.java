package co.edu.udec.poo.stiven.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Apoderado {
    private String rut;
    private String nombreCompleto;
    private PartidoPolitico partido;
    private List<MesaVotacion> mesasAsignadas = new ArrayList<>();

    public Apoderado(String rut, String nombreCompleto, PartidoPolitico partido) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.partido = partido;
    }

    public boolean asignarMesa(MesaVotacion mesa) {
        if (mesasAsignadas.size() >= 2) {
            return false; // Máximo 2 mesas
        }
        if (!mesasAsignadas.isEmpty() && !mesasAsignadas.get(0).getLocal().equals(mesa.getLocal())) {
            return false; // Deben pertenecer al mismo local de votación
        }
        mesasAsignadas.add(mesa);
        mesa.getApoderados().add(this);
        return true;
    }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public PartidoPolitico getPartido() { return partido; }
    public List<MesaVotacion> getMesasAsignadas() { return mesasAsignadas; }

    @Override
    public String toString() {
        return "Apoderado: " + nombreCompleto + " (RUT: " + rut + ") | Partido: " + partido.getNombre() + " | Mesas asignadas: " + mesasAsignadas.size();
    }
}
