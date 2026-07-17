package gtid232oecg;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {
    public static Connection conectar() {
        try {
           
            return DriverManager.getConnection("jdbc:postgresql://localhost:5432/control_mantenimiento", "postgres", "enrique");
        } catch (Exception e) { 
            e.printStackTrace(); 
            return null; 
        }
    }
}