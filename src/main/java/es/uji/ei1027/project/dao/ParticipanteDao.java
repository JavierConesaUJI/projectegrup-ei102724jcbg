package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Participante;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ParticipanteDao {
    private static final Logger log = LoggerFactory.getLogger(ParticipanteDao.class);
    private JdbcTemplate jdbcTemplate;

    // Obté el jdbcTemplate a partir del Data Source
    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    /* Afegeix el participante a la base de dades */
    public void addParticipante(Participante participante) {
        jdbcTemplate.update("INSERT INTO Participante VALUES(?, ?, ?, ?, ?, ?, ?)",
                participante.getDni(), participante.getNombre(), participante.getApellido(), participante.getCategoria(), participante.getFechaNacimiento(), participante.getEmail(), participante.getMetodoDePago());
    }

    /* Esborra el Participante de la base de dades */
    public void deleteParticipante(Participante Participante) {
        jdbcTemplate.update("DELETE FROM Participante WHERE dni=?", Participante.getDni());
    }
    /* Esborra el Participante de la base de dades */
    public void deleteParticipante(String dni) {
        jdbcTemplate.update("DELETE FROM Participante WHERE dni=?", dni);
    }

    /* Actualitza els atributs del Participante */
    public void updateParticipante(Participante Participante) {
        jdbcTemplate.update("UPDATE Participante SET nom=?, apellido=?, categoria=?, fechaNacimiento=?, email=?, metodoDePago=? WHERE dni=?",
                Participante.getNombre(), Participante.getApellido(), Participante.getCategoria(), Participante.getFechaNacimiento(), Participante.getEmail(), Participante.getMetodoDePago(), Participante.getDni());
    }

    /* Obté el Participante amb el dni donat. Torna null si no existeix. */
    public Participante getParticipante(String dniParticipante) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM Participante WHERE dni=?",
                    new ParticipanteRowMapper(),
                    dniParticipante);
        }
        catch(EmptyResultDataAccessException e) {
            return null;
        }
    }

    /* Obté tots els Participantes. Torna una llista buida si no n'hi ha cap. */
    public List<Participante> getParticipantes() {
        try {
            return jdbcTemplate.query("SELECT * FROM Participante",
                    new ParticipanteRowMapper());
        }
        catch(EmptyResultDataAccessException e) {
            return new ArrayList<Participante>();
        }

    }
}
