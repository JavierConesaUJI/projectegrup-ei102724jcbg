package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Ofrece;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OfreceRowMapper implements RowMapper<Ofrece> {
    public Ofrece mapRow(ResultSet rs, int rowNum) throws SQLException {
        Ofrece Ofrece = new Ofrece();
        Ofrece.setCodCompeticion(rs.getString("codCompeticion"));
        Ofrece.setDniVoluntario(rs.getString("dniVoluntario"));
        return Ofrece;
    }
}
