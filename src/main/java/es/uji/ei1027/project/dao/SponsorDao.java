package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Sponsor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class SponsorDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    // Añade un sponsor a la base de datos
    public void addSponsor(Sponsor sponsor) {
        jdbcTemplate.update("INSERT INTO Sponsor (cod, nombre) VALUES(?, ?)",
                sponsor.getCod(), sponsor.getNombre());
    }

    // Borra un sponsor de la base de datos
    public void deleteSponsor(Sponsor sponsor) {
        jdbcTemplate.update("DELETE FROM Sponsor WHERE cod=?", sponsor.getCod());
    }

    public void deleteSponsor(String cod) {
        jdbcTemplate.update("DELETE FROM Sponsor WHERE cod=?", cod);
    }

    // Actualiza los atributos de un sponsor
    public void updateSponsor(Sponsor sponsor) {
        jdbcTemplate.update("UPDATE Sponsor SET nombre=? WHERE cod=?",
                sponsor.getNombre(), sponsor.getCod());
    }

    // Obtiene un Sponsor con el código dado. Devuelve null si no existe
    public Sponsor getSponsor(String codSponsor) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM Sponsor WHERE cod=?",
                    new SponsorRowMapper(),
                    codSponsor);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    // Obtiene todos los sponsors. Devuelve una lista vacía si no hay ninguno
    public List<Sponsor> getSponsors() {
        try {
            return jdbcTemplate.query("SELECT * FROM Sponsor",
                    new SponsorRowMapper());
        } catch (EmptyResultDataAccessException e) {
            return new ArrayList<>();
        }
    }
}
