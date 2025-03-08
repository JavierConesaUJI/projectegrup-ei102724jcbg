package es.uji.ei1027.project.model;

public class PuntoControl {
    private String cod;
    private String localizacion;

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    @Override
    public String toString() {
        return "PuntoControl{" +
                "cod='" + cod + '\'' +
                ", localizacion='" + localizacion + '\'' +
                '}';
    }
}
