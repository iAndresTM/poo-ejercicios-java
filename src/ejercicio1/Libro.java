// 1. Crear una clase Libro que contenga los siguientes atributos:
// ISBN
// Titulo
// Autor
// Número de páginas
// Crear sus respectivos métodos get y set correspondientes para cada atributo.
// Crear el método toString() para mostrar la información relativa al libro con el siguiente formato:
//  "El libro su_titulo con ISBN su_ISBN creado por el autor su_autor tiene num_paginas páginas"
// En el fichero main, crear 2 objetos Libro (los valores que se quieran) y mostrarlos por pantalla.
// Por último, indicar cuál de los 2 tiene más páginas.

package ejercicio1;


public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int numeroDePaginas;

    
    //creando el constructor
    public Libro(String titulo, String autor, String isbn, int numeroPaginas){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.numeroDePaginas = numeroPaginas;
    }

    //Metodos

    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    public int getNumeroDePaginas() {
        return numeroDePaginas;
    }
    
    public void setNumeroDePaginas(int numeroDePaginas) {
        this.numeroDePaginas = numeroDePaginas;
    }
    
    @Override
    public String toString() {
        return "El libro: "+titulo+" con ISBN: "+isbn+" creado por el autor: "+autor+" tiene "+numeroDePaginas+" paginas";
    }

}
