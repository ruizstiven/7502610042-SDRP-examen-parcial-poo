package co.edu.udec.poo.stiven.ruiz.domain.model;

public class VocalMesa {
    private String dni;
    private String nombreCompleto;
    private boolean esPresidente;
    private MesaVotacion mesa;

    public VocalMesa(String dni, String nombreCompleto, boolean esPresidente, MesaVotacion mesa) {
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
        this.esPresidente = esPresidente;
        this.mesa = mesa;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public boolean isEsPresidente() { return esPresidente; }
    public void setEsPresidente(boolean esPresidente) { this.esPresidente = esPresidente; }
    public MesaVotacion getMesa() { return mesa; }

    @Override
    public String toString() {
        String cargo = esPresidente ? "Presidente de Mesa" : "Vocal";
        return cargo + ": " + nombreCompleto + " (DNI: " + dni + ") | Mesa #" + mesa.getNumero();
    }
}
