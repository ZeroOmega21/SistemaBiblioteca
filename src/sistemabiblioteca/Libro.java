/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemabiblioteca;

/**
 *
 * @author ASUS
 */

public class Libro extends MaterialBibliografico {
    private String titulo;
    private String Autor;
    private String Categoria;
    
    public Libro(String codigo, String titulo, String Autor, String Categoria, int Ejemplares_disponibles, int prestados){
        super(codigo, Ejemplares_disponibles, prestados);
        this.titulo = titulo;
        this.Autor = Autor;
        this.Categoria = Categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String Autor) {
        this.Autor = Autor;
    }

    public String getCategoria() {
        return Categoria;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    }
    
    
}
