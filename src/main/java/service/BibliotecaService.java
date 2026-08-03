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
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void removerLivro(String nome){
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(nome)) {
                livros.remove(livro);
                System.out.println("Livro removido com sucesso!");
                break;
            }else {
                System.out.println("Livro não encontrado.");
            }
        }
    }

    public void emprestarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                livro.emprestar();
                System.out.println("Livro emprestado.");
                break;
            }
        }
    }

    public void devolverLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                livro.devolver();
                System.out.println("Livro devolvido.");
                break;
            }
        }
    }

    public void listarTodosLivros(){
        for (Livro livro : this.livros){
            System.out.println(livro);
        }
    }

    public void listarLivrosDisponiveis(){
        for (Livro livro : this.livros){
            if (!livro.isEmprestado())
            System.out.println(livro);
        }
    }

    public void listarLivrosEmprestados(){
        for (Livro livro : this.livros){
            if (livro.isEmprestado())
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
