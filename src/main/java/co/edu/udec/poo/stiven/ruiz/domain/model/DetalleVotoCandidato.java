package co.edu.udec.poo.stiven.ruiz.domain.model;

public class DetalleVotoCandidato {
    private int cantidadVotos;
    private Candidato candidato;
    private Escrutinio escrutinio;

    public DetalleVotoCandidato(int cantidadVotos, Candidato candidato, Escrutinio escrutinio) {
        this.cantidadVotos = cantidadVotos;
        this.candidato = candidato;
        this.escrutinio = escrutinio;
    }

    public int getCantidadVotos() { return cantidadVotos; }
    public void setCantidadVotos(int cantidadVotos) { this.cantidadVotos = cantidadVotos; }
    public Candidato getCandidato() { return candidato; }
    public Escrutinio getEscrutinio() { return escrutinio; }

    @Override
    public String toString() {
        return "Candidato: " + candidato.getNombreCompleto() + " -> " + cantidadVotos + " votos";
    }
}
