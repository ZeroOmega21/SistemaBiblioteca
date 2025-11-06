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
public class MiembroBiblioteca extends Persona{
    private int NumSocio; //Seria como la id del miembro
    private Date fechaInscripsion;
    private Date fechaFinalizacion;

    public MiembroBiblioteca(int NumSocio, Date fechaInscripsion, Date fechaFinalizacion, String DNI, String nombre, Date fechaNacimiento) {
        super(DNI, nombre, fechaNacimiento);
        this.NumSocio = NumSocio;
        this.fechaInscripsion = fechaInscripsion;
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public int getNumSocio() {
        return NumSocio;
    }

    public void setNumSocio(int NumSocio) {
        this.NumSocio = NumSocio;
    }

    public Date getFechaInscripsion() {
        return fechaInscripsion;
    }

    public void setFechaInscripsion(Date fechaInscripsion) {
        this.fechaInscripsion = fechaInscripsion;
    }

    public Date getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(Date fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }   
    
}
