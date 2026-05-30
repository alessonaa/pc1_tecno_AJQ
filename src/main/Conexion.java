
package main;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {
    private static String User = "root";
    private static String Password = "admin";
    private static String URL = "jdbc:mysql://localhost:3306/pcUno";
    
    public Connection getConnection (){
        Connection conx = null;
        try{
            conx = (Connection)DriverManager.getConnection(URL, User, Password);
            System.out.println("- Conexion establecida ! ");
        }catch(SQLException e){
            System.out.println(" Error en la CONEXION");
        }
        return conx;
    }
}
