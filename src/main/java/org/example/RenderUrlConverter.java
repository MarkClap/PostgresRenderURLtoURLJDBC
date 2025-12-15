package org.example;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class RenderUrlConverter {
    public static void main(String[] args) {
        // Usar Url Internal para servicios dentro de Render
        // Usar Url External para cualquier otro host
        String url = "Introducir url de Render conector";

        // Quitar el `postgresql://`
        url = url.replace("postgresql://", "");

        // Separar usuario:password de host/base
        String[] splitUser = url.split("@");
        String userPass = splitUser[0];
        String hostDb = splitUser[1];

        // Separar user y password
        String username = userPass.split(":")[0];
        String password = userPass.split(":")[1];

        // URL encode a la contraseña
        String encodedPassword = URLEncoder.encode(password, StandardCharsets.UTF_8);

        // Construir la URL JDBC válida
        String jdbcUrl = "jdbc:postgresql://" + hostDb;

        System.out.println("JDBC URL: " + jdbcUrl);
        System.out.println("Username: " + username);
        System.out.println("Password: " + encodedPassword);
    }
}
