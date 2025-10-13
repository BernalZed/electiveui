
package JDBC;

import UI.Login;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class jdbcConnection {
    private static String URL = "jdbc:mysql://localhost:3306/inkei?serverTimezone=Asia/Kuala_Lumpur";
    private static String user = "root";
    private static String password = "root";
    
        public static Connection getConnection() {
            Login sf = new Login();
            Connection con = null;
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    con = DriverManager.getConnection(URL, user, password);
                } catch (ClassNotFoundException classNotFoundException) {
                    JOptionPane.showMessageDialog(sf, classNotFoundException.getMessage());
                } catch (SQLException exception) {
                    JOptionPane.showMessageDialog(sf, exception.getMessage());
                }
            return con;
        }
}
