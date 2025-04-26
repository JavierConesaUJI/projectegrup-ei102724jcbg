package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.RegistroTiempo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RegistroTiempoDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    // Añadir un registro de tiempo
    public void addRegistroTiempo(RegistroTiempo registro) {
        jdbcTemplate.update("INSERT INTO RegistroTiempo (cod, tiempo, comentarios, codPuntoControl, codInscripcion) VALUES(?, ?, ?, ?, ?)",
                registro.getCod(), registro.getTiempo(), registro.getComentarios(),
                registro.getCodPuntoControl(), registro.getCodInscripcion());
    }

    // Eliminar un registro de tiempo por objeto
    public void deleteRegistroTiempo(RegistroTiempo registro) {
        jdbcTemplate.update("DELETE FROM RegistroTiempo WHERE cod=?", registro.getCod());
    }

    // Eliminar un registro de tiempo por código
    public void deleteRegistroTiempo(String cod) {
        jdbcTemplate.update("DELETE FROM RegistroTiempo WHERE cod=?", cod);
    }

    // Actualizar un registro de tiempo
    public void updateRegistroTiempo(RegistroTiempo registro) {
        jdbcTemplate.update("UPDATE RegistroTiempo SET tiempo=?, comentarios=?, codPuntoControl=?, codInscripcion=? WHERE cod=?",
                registro.getTiempo(), registro.getComentarios(), registro.getCodPuntoControl(), registro.getCodInscripcion(), registro.getCod());
    }

    // Obtener un registro de tiempo por código
    public RegistroTiempo getRegistroTiempo(String cod) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM RegistroTiempo WHERE cod=?",
                    new RegistroTiempoRowMapper(), cod);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    // Obtener todos los registros de tiempo
    public List<RegistroTiempo> getRegistrosTiempo() {
        try {
            return jdbcTemplate.query("SELECT * FROM RegistroTiempo",
                    new RegistroTiempoRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }

    public List<RegistroTiempo> getRegistrosPorCarrera(String codCarrera) {
        String sql = "SELECT rt.* " + "FROM RegistroTiempo rt " + "JOIN Inscripcion i ON rt.codInscripcion = i.cod " + "WHERE i.codCarrera = ?";
        try {
            return jdbcTemplate.query(sql, new RegistroTiempoRowMapper(), codCarrera);
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }


}
