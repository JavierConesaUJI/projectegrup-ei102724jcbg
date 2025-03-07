package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Inscripcion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class InscripcionRowMapper implements RowMapper<Inscripcion> {
    @Override
    public Inscripcion mapRow(ResultSet rs, int rowNum) throws SQLException {
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setCod(rs.getString("cod"));
        inscripcion.setHora(rs.getObject("hora", Date.class));
        inscripcion.setCodCarrera(rs.getString("codCarrera"));
        inscripcion.setDniParticipante(rs.getString("dniParticipante"));
        return inscripcion;
    }
}
