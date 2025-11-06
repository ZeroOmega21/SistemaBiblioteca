/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca;
import Vista.MiembroWindow;
import java.util.Date;

/**
 *
 * @author ASUS
 */
public class Administrador extends Persona {
    private String Nombre;
    private String Contraseña;

    public Administrador(String Nombre, String Contraseña, String DNI, String nombre, Date fechaNacimiento) {
        super(DNI, nombre, fechaNacimiento);
        this.Nombre = Nombre;
        this.Contraseña = Contraseña;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getContraseña() {
        return Contraseña;
    }

    public void setContraseña(String Contraseña) {
        this.Contraseña = Contraseña;
    }


    
}
