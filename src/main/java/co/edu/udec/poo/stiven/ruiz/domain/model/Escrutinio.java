package co.edu.udec.poo.stiven.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Escrutinio {
    private int votosEmitidos;
    private int votosBlancos;
    private int votosNulos;
    private MesaVotacion mesa;
    private List<DetalleVotoCandidato> detalles = new ArrayList<>();

    public Escrutinio(int votosEmitidos, int votosBlancos, int votosNulos, MesaVotacion mesa) {
        this.votosEmitidos = votosEmitidos;
        this.votosBlancos = votosBlancos;
        this.votosNulos = votosNulos;
        this.mesa = mesa;
    }

    public double calcularPorcentaje(Candidato candidato) {
        if (votosEmitidos == 0) return 0.0;
        for (DetalleVotoCandidato d : detalles) {
            if (d.getCandidato().equals(candidato)) {
                return (d.getCantidadVotos() * 100.0) / votosEmitidos;
            }
        }
        return 0.0;
    }

    public int getVotosEmitidos() { return votosEmitidos; }
    public void setVotosEmitidos(int votosEmitidos) { this.votosEmitidos = votosEmitidos; }
    public int getVotosBlancos() { return votosBlancos; }
    public void setVotosBlancos(int votosBlancos) { this.votosBlancos = votosBlancos; }
    public int getVotosNulos() { return votosNulos; }
    public void setVotosNulos(int votosNulos) { this.votosNulos = votosNulos; }
    public MesaVotacion getMesa() { return mesa; }
    public List<DetalleVotoCandidato> getDetalles() { return detalles; }

    @Override
    public String toString() {
        return "Escrutinio Mesa #" + mesa.getNumero() + " -> Emitidos: " + votosEmitidos + ", Blancos: " + votosBlancos + ", Nulos: " + votosNulos;
    }
}
