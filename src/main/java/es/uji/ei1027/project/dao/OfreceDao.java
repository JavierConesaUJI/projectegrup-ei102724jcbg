package es.uji.ei1027.project.dao;

import es.uji.ei1027.project.model.Ofrece;
import es.uji.ei1027.project.model.Promotor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OfreceDao {

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setDataSource(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }


    // Añade Ofrece a la base de datos
    public void addOfrece(Ofrece ofrece){
        jdbcTemplate.update("INSERT INTO Ofrece VALUES(?, ?)",
                ofrece.getCodCompeticion(), ofrece.getDniVoluntario());
    }

    // Borra Ofrece de la base de datos
    public void deleteOfrece(Ofrece ofrece){
        jdbcTemplate.update("DELETE FROM Ofrece WHERE codCompeticion=? AND dniVoluntario=?", ofrece.getCodCompeticion(), ofrece.getDniVoluntario());
    }

    public void deleteOfrece(String codCompeticion, String dniVoluntario){
        jdbcTemplate.update("DELETE FROM Ofrece WHERE codCompeticion=? AND dniVoluntario=?", codCompeticion, dniVoluntario);
    }

    // Actualiza los atributos del Ofrece
    public void updateOfrece(Ofrece ofrece){
        jdbcTemplate.update("UPDATE Ofrece SET codCompeticion=?, dniVoluntario=? WHERE codCompeticion=? AND dniVoluntario=?",
                ofrece.getCodCompeticion(), ofrece.getDniVoluntario(), ofrece.getCodCompeticion(), ofrece.getDniVoluntario());
    }

    //Obtiene el Ofrece con el codCompeticion y dniVoluntario dado. Devuelve null si no existe
    public Ofrece getOfrece(String codCompeticion, String dniVoluntario){
        try{
            return jdbcTemplate.queryForObject("SELECT * FROM Ofrece WHERE codCompeticion=? AND dniVoluntario=?",
                    new OfreceRowMapper(),
                    codCompeticion,
                    dniVoluntario);
        }
        catch(EmptyResultDataAccessException e){
            return null;
        }
    }

    //Obtiene todos los Ofrece. Devuelve una lista vacía si no hay ninguno
    public List<Ofrece> getOfrece(){
        try{
            return jdbcTemplate.query("SELECT * FROM Ofrece",
                    new OfreceRowMapper());

        }
        catch(EmptyResultDataAccessException e){
            return new ArrayList<Ofrece>();
        }
    }

}
