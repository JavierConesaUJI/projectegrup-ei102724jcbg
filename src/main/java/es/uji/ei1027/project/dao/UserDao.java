package es.uji.ei1027.project.dao;

import java.util.Collection;
import es.uji.ei1027.project.model.UserDetails;

public interface UserDao {
    UserDetails loadUserByUsername(String username, String password);
    Collection<UserDetails> listAllUsers();
    void addUser(UserDetails user);
    String getPromotorDniByUsername(String username);
}