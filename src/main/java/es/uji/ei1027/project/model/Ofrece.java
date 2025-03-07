package es.uji.ei1027.project.model;

public class Ofrece {
    private String codCompeticion;
    private String dniVoluntario;

    public Ofrece(){}

    public String getDniVoluntario() {
        return dniVoluntario;
    }

    public void setDniVoluntario(String dniVoluntario) {
        this.dniVoluntario = dniVoluntario;
    }

    public String getCodCompeticion() {
        return codCompeticion;
    }

    public void setCodCompeticion(String codCompeticion) {
        this.codCompeticion = codCompeticion;
    }

    @Override
    public String toString() {
        return "Ofrece{" +
                "codCompeticion='" + codCompeticion + '\'' +
                ", dniVoluntario='" + dniVoluntario + '\'' +
                '}';
    }
}
