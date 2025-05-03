package es.uji.ei1027.project.model;

import java.sql.Time;
import java.util.Date;

public class Inscripcion {
    private String cod;
    private Time tiempometa;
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

    public Time getTiempometa() {
        return tiempometa;
    }

    public void setTiempometa(Time tiempometa) {
        this.tiempometa = tiempometa;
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
                ", hora=" + tiempometa +
                ", codCarrera='" + codCarrera + '\'' +
                ", dniParticipante='" + dniParticipante + '\'' +
                '}';
    }
}
