package es.uji.ei1027.project.model;

import java.sql.Time;

public class Inscripcion {
    private String cod;
    private Time hora;
    private String codCarrera;
    private String dniParticipante;

    public Inscripcion() {
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public Time getHora() {
        return hora;
    }

    public void setHora(Time hora) {
        this.hora = hora;
    }

    public String getCodCarrera() {
        return codCarrera;
    }

    public void setCodCarrera(String codCarrera) {
        this.codCarrera = codCarrera;
    }

    public String getDniParticipante() {
        return dniParticipante;
    }

    public void setDniParticipante(String dniParticipante) {
        this.dniParticipante = dniParticipante;
    }

    @Override
    public String toString() {
        return "Inscripcion{" +
                "cod='" + cod + '\'' +
                ", hora=" + hora +
                ", codCarrera='" + codCarrera + '\'' +
                ", dniParticipante='" + dniParticipante + '\'' +
                '}';
    }
}
