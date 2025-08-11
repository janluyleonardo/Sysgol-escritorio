
package ventanas;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;


public class Conectar_torneo {
    
    Connection conectar = null;

    public Connection conexion() {
        try {
            //Class.forName("com.mysql.jdbc.Driver");
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = (Connection) DriverManager.getConnection("jdbc:mysql://127.0.0.1/equipos", "MORJAN", "Moreno.880501");
            System.out.println("Conexion correcta");
        } catch (Exception e) {
            System.out.println(""+e);
            JOptionPane.showMessageDialog(null,e,"ERROR EN CONEXIÓN A DB",JOptionPane.ERROR_MESSAGE);
        }
        return conectar;
    }
    
}
