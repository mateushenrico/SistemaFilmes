package model;

public class Filme {

    private int id;
    private String titulo;
    private String categoria;
    private int ano;

    public Filme() {
    }

    public Filme(int id, String titulo, String categoria, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.categoria = categoria;
        this.ano = ano;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
}