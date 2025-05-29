package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Carrera;
import es.uji.ei1027.project.model.Competicion;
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
public class CarreraDao {
    private static final Logger LOG = LoggerFactory.getLogger( CarreraDao.class);
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void addCarrera(Carrera carrera) {
        jdbcTemplate.update("INSERT INTO Carrera VALUES(?, ?, ?, ?, ?, ?, ?, ?)",
                carrera.getCod(), carrera.getDistancia(), carrera.getAltitud(), carrera.getInicio(), carrera.getFin(), carrera.getCategoria(), carrera.getCodCompeticion(), carrera.getPrecio());
    }
    public void deleteCarrera(Carrera carrera) {
        jdbcTemplate.update("DELETE FROM Carrera WHERE cod=?", carrera.getCod());
    }

    public void deleteCarrera(String cod) {
        jdbcTemplate.update("DELETE FROM Carrera WHERE cod=?", cod);
    }




    public void updateCarrera(Carrera carrera) {
        jdbcTemplate.update("UPDATE Carrera SET distancia=?, altitud=?, inicio=?, fin=?, categoria=?, precio=?, codCompeticion=? WHERE cod=?",
                carrera.getDistancia(), carrera.getAltitud(), carrera.getInicio(), carrera.getFin(), carrera.getCategoria(), carrera.getPrecio(), carrera.getCodCompeticion(), carrera.getCod());
    }

    public Carrera getCarrera(String codCarrera) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM Carrera WHERE cod=?",
                    new CarreraRowMapper(),
                    codCarrera);
        }
        catch(EmptyResultDataAccessException e) {
            return null;
        }
    }

    public List<Carrera> getCarrera() {
        try {
            return jdbcTemplate.query("SELECT * FROM Carrera",
                    new CarreraRowMapper());
        }
        catch(EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }

    }

    public List<Carrera> getCarrerasPorCompeticion(String codCompeticion) {
        try {
            return jdbcTemplate.query("SELECT * FROM Carrera WHERE codCompeticion = ?",
                    new CarreraRowMapper(), codCompeticion);
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public List<Carrera> getCarrerasByCompeticion(String codCompeticion) {
        try {
            return jdbcTemplate.query("SELECT * FROM Carrera WHERE codCompeticion = ?",
                    new CarreraRowMapper(), codCompeticion);
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
    public List<Carrera> getCarrerasPorParticipante(String dniParticipante) {
        try {
            return jdbcTemplate.query(
                    "SELECT c.* FROM Carrera c JOIN Inscripcion i ON c.cod = i.codCarrera WHERE i.dniParticipante = ?",
                    new CarreraRowMapper(), dniParticipante);
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public Carrera getCarreraCod(String cod) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM Carrera WHERE cod=?", new CarreraRowMapper(), cod);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
    public Competicion getCompeticion(String codCompeticion) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM Competicion WHERE cod=?", new CompeticionRowMapper(), codCompeticion);
        } catch (EmptyResultDataAccessException e) {
            LOG.error("Error al obtener competicion: {}", e.getMessage());
            return null;
        }
    }

}
