package es.uji.ei1027.project.model;

public class Carrera {
    private String cod;
    private float distancia;
    private float altitud;
    private String inicio;
    private String fin;
    private String categoria;
    private float precio;
    private String codCompeticion;

    public Carrera() {
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public float getDistancia() {
        return distancia;
    }

    public void setDistancia(float distancia) {
        this.distancia = distancia;
    }

    public float getAltitud() {
        return altitud;
    }

    public void setAltitud(float altitud) {
        this.altitud = altitud;
    }

    public String getInicio() {
        return inicio;
    }

    public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    public float getPrecio() {
        return precio;
    }
    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public String getFin() {
        return fin;
    }

    public void setFin(String fin) {
        this.fin = fin;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCodCompeticion() {
        return codCompeticion;
    }

    public void setCodCompeticion(String codCompeticion) {
        this.codCompeticion = codCompeticion;
    }

    @Override
    public String toString() {
        return "Carrera{" +
                "cod='" + cod + '\'' +
                ", distancia=" + distancia +
                ", altitud=" + altitud +
                ", inicio='" + inicio + '\'' +
                ", fin='" + fin + '\'' +
                ", categoria='" + categoria + '\'' +
                ", codCompeticion='" + codCompeticion + '\'' +
                '}';
    }
}
