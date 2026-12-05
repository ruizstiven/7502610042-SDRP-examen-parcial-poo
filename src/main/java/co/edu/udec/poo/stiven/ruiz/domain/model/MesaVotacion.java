package co.edu.udec.poo.stiven.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

public class MesaVotacion {
    private int numero;
    private String ubicacion;
    private String genero;
    private int cantidadVotantes;
    private LocalVotacion local;
    private List<VocalMesa> vocales = new ArrayList<>();
    private List<Apoderado> apoderados = new ArrayList<>();
    private Escrutinio escrutinio;

    public MesaVotacion(int numero, String ubicacion, String genero, int cantidadVotantes, LocalVotacion local) {
        this.numero = numero;
        this.ubicacion = ubicacion;
        this.genero = genero;
        this.cantidadVotantes = cantidadVotantes;
        this.local = local;
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getCantidadVotantes() { return cantidadVotantes; }
    public void setCantidadVotantes(int cantidadVotantes) { this.cantidadVotantes = cantidadVotantes; }
    public LocalVotacion getLocal() { return local; }
    public List<VocalMesa> getVocales() { return vocales; }
    public List<Apoderado> getApoderados() { return apoderados; }
    public Escrutinio getEscrutinio() { return escrutinio; }
    public void setEscrutinio(Escrutinio escrutinio) { this.escrutinio = escrutinio; }

    @Override
    public String toString() {
        return "Mesa #" + numero + " [" + genero + "] - Ubicación: " + ubicacion + " | Votantes: " + cantidadVotantes + " | Local: " + local.getNombre();
    }
}
