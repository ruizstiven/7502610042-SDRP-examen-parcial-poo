package co.edu.udec.poo.stiven.ruiz.domain.model;

public class Candidato {
    private String dni;
    private String nombreCompleto;
    private Comuna comuna;
    private PartidoPolitico partido;

    public Candidato(String dni, String nombreCompleto, Comuna comuna, PartidoPolitico partido) {
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
        this.comuna = comuna;
        this.partido = partido;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public Comuna getComuna() { return comuna; }
    public PartidoPolitico getPartido() { return partido; }

    @Override
    public String toString() {
        return "Candidato: " + nombreCompleto + " (DNI: " + dni + ") | Partido: " + partido.getNombre() + " | Comuna: " + comuna.getNombre();
    }
}
