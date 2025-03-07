package es.uji.ei1027.project.dao;


import es.uji.ei1027.project.model.Club;
import es.uji.ei1027.project.model.Competicion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class CompeticionRowMapper implements RowMapper<Competicion> {
    @Override
    public Competicion mapRow(ResultSet rs, int rowNum) throws SQLException {
        Competicion competicion = new Competicion();
        competicion.setCod(rs.getString("cod"));
        competicion.setNombre(rs.getString("nombre"));
        competicion.setLocalizacion(rs.getString("localizacion"));
        competicion.setFechaFin(rs.getObject("fechaInicio", Date.class));
        competicion.setFechaFin(rs.getObject("fechaFin", Date.class));
        competicion.setTasaDeRegistro(rs.getDouble("tasaDeResgistro"));
        competicion.setDniPromotor(rs.getString("dniPromotor"));

        return competicion;
    }
}
