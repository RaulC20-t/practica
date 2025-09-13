/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.io.File;
import javax.swing.JOptionPane;
import java.sql.Statement;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.nio.file.Path;
import java.nio.file.Paths;
/**
 *
 * @author Juan Raul Cahuec Toj
 */
public class CreateConection {
    static Properties config = new Properties ();
    String hostname = null;
    String port = null;
    String database = null;
    String username = null;
    String password = null;
    
public CreateConection (){
    String path = "C:\\Users\\Juan Raul Cahuec Toj\\OneDrive - Universidad Mariano Gálvez\\Documentos\\New Folder\\ProyectoFinal\\src\\Conexion\\db_config.properties";
    InputStream in = null;
    try {
        in = Files.newInputStream (Paths.get(path));
        config.load(in);
        in.close();
    } catch (IOException ex) {
        ex.printStackTrace();
    } finally {
            try {
                in.close();
            } catch (IOException ex){
                ex.printStackTrace();
            }
    }
    loadProperties();
}
public void loadProperties (){
    hostname = config.getProperty("hostname");
    port = config.getProperty("port");
    database = config.getProperty("database");
    username = config.getProperty("username");
    password = config.getProperty("password");
}
public Connection getConection () throws SQLException{
    Connection conn = null;
    
    String jdbcUrl = "jdbc:postgresql://"+this.hostname+":"+
        this.port + "/" + this.database;
   
conn = DriverManager.getConnection(jdbcUrl, username, password);
System.out.println("Conexion Establecida");

return conn;
}
}