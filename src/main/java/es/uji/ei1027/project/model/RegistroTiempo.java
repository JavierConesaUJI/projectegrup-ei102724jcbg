package es.uji.ei1027.project.model;

public class RegistroTiempo {
    private String cod;
    private double tiempo;
    private String comentarios;
    private String codPuntoControl;
    private String codInscripcion;

    public RegistroTiempo() {
    }

    public RegistroTiempo(String cod, double tiempo, String comentarios, String codPuntoControl, String codInscripcion) {
        this.cod = cod;
        this.tiempo = tiempo;
        this.comentarios = comentarios;
        this.codPuntoControl = codPuntoControl;
        this.codInscripcion = codInscripcion;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public double getTiempo() {
        return tiempo;
    }

    public void setTiempo(double tiempo) {
        this.tiempo = tiempo;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public String getCodPuntoControl() {
        return codPuntoControl;
    }

    public void setCodPuntoControl(String codPuntoControl) {
        this.codPuntoControl = codPuntoControl;
    }

    public String getCodInscripcion() {
        return codInscripcion;
    }

    public void setCodInscripcion(String codInscripcion) {
        this.codInscripcion = codInscripcion;
    }

    @Override
    public String toString() {
        return "RegistroTiempo{" +
                "cod='" + cod + '\'' +
                ", tiempo=" + tiempo +
                ", comentarios='" + comentarios + '\'' +
                ", codPuntoControl='" + codPuntoControl + '\'' +
                ", codInscripcion='" + codInscripcion + '\'' +
                '}';
    }
}
