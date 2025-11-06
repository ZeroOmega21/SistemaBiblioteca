/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca;

import java.util.Date;



/**
 *
 * @author ASUS
 */
public class Prestamo {
    private int id_prestamo;
    private String codigo;
    private String DNI;
    private Date fechaPrestamo;
    private Date fechaTermino;
    
    public Prestamo(int id_prestamo, Persona persona, Libro libro, Date fechaPrestamo, Date fechaTermino) {
        this.id_prestamo = id_prestamo;
        this.codigo = libro.getCodigo();
        this.DNI = persona.getDNI();
        this.fechaPrestamo = fechaPrestamo;
        this.fechaTermino = fechaTermino;
    }

    public int getId_prestamo() {
        return id_prestamo;
    }

    public void setId_prestamo(int id_prestamo) {
        this.id_prestamo = id_prestamo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Date getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(Date fechaTermino) {
        this.fechaTermino = fechaTermino;
    }
    
    
}
