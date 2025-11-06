/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca;

/**
 *
 * @author ASUS
 */
public class MaterialBibliografico {
    private String codigo;
    private int Ejemplares_disponibles;
    private int prestados;

    public MaterialBibliografico(String codigo, int Ejemplares_disponibles, int prestados ){
        this.codigo = codigo;
        this.Ejemplares_disponibles = Ejemplares_disponibles;
        this.prestados = prestados;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getEjemplares_disponibles() {
        return Ejemplares_disponibles;
    }

    public void setEjemplares_disponibles(int Ejemplares_disponibles) {
        this.Ejemplares_disponibles = Ejemplares_disponibles;
    }

    public int getPrestados() {
        return prestados;
    }

    public void setPrestados(int prestados) {
        this.prestados = prestados;
    }
    
    
}