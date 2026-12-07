package cl.duoc.colegio.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private Connection cone;

    public Conexion() {
        try{
            String url = "jdbc:mysql://localhost:3306/colegio_caramelo";
            String user = "root";
            String password = "";
            cone = DriverManager.getConnection(url, user, password);
        }catch (Exception e){
            System.err.println(e.getMessage());
        }
    }

    public Connection getCone() {
        return cone;
    }
}
