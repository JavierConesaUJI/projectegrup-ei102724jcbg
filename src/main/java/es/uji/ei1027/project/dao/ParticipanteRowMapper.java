package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Participante;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class ParticipanteRowMapper implements RowMapper<Participante> {
    public Participante mapRow(ResultSet rs, int rowNum) throws SQLException {
        Participante Participante = new Participante();
        Participante.setDni(rs.getString("dni"));
        Participante.setNombre(rs.getString("nombre"));
        Participante.setApellido(rs.getString("apellido"));
        Participante.setCategoria(rs.getString("categoria"));
        Participante.setFechaNacimiento(rs.getObject("fechaNacimiento", Date.class));
        Participante.setEmail(rs.getString("email"));
        Participante.setMetodoDePago(rs.getString("metodoDePago"));
        return Participante;
    }
}
