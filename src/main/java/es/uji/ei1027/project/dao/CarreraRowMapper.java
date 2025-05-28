package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Carrera;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;


public class CarreraRowMapper implements RowMapper<Carrera> {
    @Override
    public Carrera mapRow(ResultSet rs, int rowNum) throws SQLException {
        Carrera Carrera = new Carrera();
        Carrera.setCod(rs.getString("cod"));
        Carrera.setDistancia(rs.getFloat("distancia"));
        Carrera.setAltitud(rs.getFloat("altitud"));
        Carrera.setInicio(rs.getString("inicio"));
        Carrera.setFin(rs.getString("fin"));
        Carrera.setCategoria(rs.getString("categoria"));
        Carrera.setPrecio(rs.getFloat("precio"));
        Carrera.setCodCompeticion(rs.getString("codCompeticion"));
        return Carrera;
    }
}
