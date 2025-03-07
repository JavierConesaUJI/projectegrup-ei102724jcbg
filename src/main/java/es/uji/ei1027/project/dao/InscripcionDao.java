package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.EmpresaExterna;
import es.uji.ei1027.project.model.Inscripcion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InscripcionDao {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }


    public void addInscripcion(Inscripcion inscripcion) {
        jdbcTemplate.update("INSERT INTO Inscripcion (cod, hora, codCarrera, dniParticipante) VALUES(?, ?, ?, ?)",
                inscripcion.getCod(), inscripcion.getHora(), inscripcion.getCodCarrera(), inscripcion.getDniParticipante());
    }

    public void deleteInscripcion(Inscripcion inscripcion) {
        jdbcTemplate.update("DELETE FROM Inscripcion WHERE cod=?", inscripcion.getCod());
    }

    public void deleteInscripcion(String cod) {
        jdbcTemplate.update("DELETE FROM Inscripcion WHERE cod=?", cod);
    }


    public void updateInscripcion(Inscripcion inscripcion) {
        jdbcTemplate.update("UPDATE Inscripcion SET hora=?, codCarrera=?, dniParticipante=? WHERE cod=?",
                inscripcion.getHora(), inscripcion.getCodCarrera(), inscripcion.getDniParticipante(), inscripcion.getCod());
    }


    public Inscripcion getInscripcion(String cod) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM Inscripcion WHERE cod=?",
                    new InscripcionRowMapper(), cod);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Inscripcion> getInscripcion() {
        try {
            return jdbcTemplate.query("SELECT * FROM Inscripcion",
                    new InscripcionRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}
