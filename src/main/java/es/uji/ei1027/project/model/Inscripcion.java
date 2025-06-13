package es.uji.ei1027.project.model;

import java.sql.Time;

public class Inscripcion {
    private String cod;
    private Time tiempometa;
    private String codCarrera;
    private String dniParticipante;
    private String codCategoriaEdad;
    private String sexoParticipante;
    private String dorsal;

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

    public String getCodCategoriaEdad() {
        return codCategoriaEdad;
    }

    public void setCodCategoriaEdad(String codCategoriaEdad) {
        this.codCategoriaEdad = codCategoriaEdad;
    }

    public String getSexoParticipante() {
        return sexoParticipante;
    }

    public void setSexoParticipante(String sexoParticipante) {
        this.sexoParticipante = sexoParticipante;
    }

    public void setDorsal(String dorsal) {this.dorsal = dorsal;}

    public String getDorsal(){return this.dorsal;}

    @Override
    public String toString() {
        return "Inscripcion{" +
                "cod='" + cod + '\'' +
                ", tiempometa=" + tiempometa +
                ", codCarrera='" + codCarrera + '\'' +
                ", dniParticipante='" + dniParticipante + '\'' +
                ", codCategoriaEdad='" + codCategoriaEdad + '\'' +
                ", sexoParticipante='" + sexoParticipante + '\'' +
                ", dorsal='" + dorsal + '\'' +
                '}';
    }
}
