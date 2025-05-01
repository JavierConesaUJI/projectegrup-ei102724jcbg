package es.uji.ei1027.project;
import es.uji.ei1027.project.dao.FakeUserProvider;
import es.uji.ei1027.project.model.UserDetails;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class FakeUserProviderToFile {

    public static void main(String[] args) {
        FakeUserProvider fakeUserProvider = new FakeUserProvider();
        Collection<UserDetails> users = fakeUserProvider.listAllUsers();

        String filename = "fake_users.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Username\tPassword (Encrypted)\n"); // Header
            for (UserDetails user : users) {
                writer.write(user.getUsername() + "\t" + user.getPassword() + "\n");
            }
            System.out.println("User data written to " + filename);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}