/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;

import Conexion.CreateConection;
import java.sql.SQLException;


/**
 *
 * @author Juan Raul Cahuec Toj
 */
public class MainPrincipal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
        // TODO code application logic here
        CreateConection conexionPostgres = new CreateConection ();
            conexionPostgres.getConection();
    }
    
}
