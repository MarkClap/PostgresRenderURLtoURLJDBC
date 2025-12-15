package org.example;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class PostgresUrlConverter {

    public static void main(String[] args) {

        String url = "Introducir la url de conexion Neon Postgres";
        convertToJDBC(url);
    }

    // Método para convertir la URL de Postgres a JDBC
    public static void convertToJDBC(String url) {
        url = url.replace("postgresql://", "");

        String[] splitUserHost = url.split("@");
        String userPass = splitUserHost[0];
        String hostDbParams = splitUserHost[1];
        String username = userPass.split(":")[0];
        String password = userPass.split(":")[1];
        String encodedPassword = URLEncoder.encode(password, StandardCharsets.UTF_8);
        String[] hostDb = hostDbParams.split("/");
        String host = hostDb[0];
        String dbName = hostDb[1].split("\\?")[0];
        String params = hostDbParams.split("\\?").length > 1 ? hostDbParams.split("\\?")[1] : "";
        String jdbcUrl = "jdbc:postgresql://" + host + "/" + dbName;

        // Imprimir la URL JDBC y el usuario/contraseña
        System.out.println("JDBC URL: " + jdbcUrl);
        System.out.println("Username: " + username);
        System.out.println("Password: " + encodedPassword);
        if (!params.isEmpty()) {
            System.out.println("Extra parameters: " + params);
        }
    }
}

