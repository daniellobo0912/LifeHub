package br.com.lifehub;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexaoBanco {

    public static Connection conectar() throws SQLException, IOException {
        Properties config = new Properties();

        try (InputStream arquivo = ConexaoBanco.class.getResourceAsStream("/db.properties")) {
            config.load(arquivo);
        }

        return DriverManager.getConnection(
                config.getProperty("url"),
                config.getProperty("usuario"),
                config.getProperty("senha"));
    }
}