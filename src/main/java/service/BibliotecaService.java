package service;

import entities.Livro;

import java.util.ArrayList;

public class BibliotecaService {

    private ArrayList<Livro> livros;

    public BibliotecaService() {
        this.livros = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro){
        this.livros.add(livro);
    }

    public void removerLivro(String nome){
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(nome)) {
                livros.remove(livro);
                break;
            }
        }
    }

    public void listarTodosLivros(){
        for (Livro livro : this.livros){
            System.out.println(livro);
        }
    }


    public ArrayList<Livro> getLivros() {
        return livros;
    }
    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }


}
