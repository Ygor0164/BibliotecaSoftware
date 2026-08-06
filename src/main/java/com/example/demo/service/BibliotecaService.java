package com.example.demo.service;

import com.example.demo.entities.Autor;
import com.example.demo.entities.Livro;
import com.example.demo.repository.AutorRepository;
import com.example.demo.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class BibliotecaService {

    LivroRepository livroRepository;
    AutorRepository autorRepository;

    public BibliotecaService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public void cadastrarLivro(Livro livro) {
        if (livroRepository.existsByTituloIgnoreCase(livro.getTitulo())) {
            System.out.println("Ja existe um livro cadastrado com esse titulo");
            return;
        }

        livroRepository.save(livro);
        System.out.println("Livro cadastrado com sucesso!");
    }


    public void removerLivro(int id) {

        Optional<Livro> livro = livroRepository.findById(id);

        if (livro.isPresent()) {
            livroRepository.delete(livro.get());
            System.out.println("Livro removido com sucesso!");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public void emprestarLivro(int id) {
        Optional<Livro> livro = livroRepository.findById(id);

        if (livro.isPresent()) {
            if (!livro.get().isEmprestado()) {
                livro.get().setEmprestado(true);
                livroRepository.save(livro.get());
                System.out.println("Livro emprestado com sucesso!");
            }else  {
                System.out.println("Livro Ja esta emprestado!");
            }

        } else {
            System.out.println("Livro nao encontrado.");
        }

    }

    public void devolverLivro(int id) {
        Optional<Livro> livro = livroRepository.findById(id);

        if (livro.isPresent()) {
            if (livro.get().isEmprestado()) {
                livro.get().setEmprestado(false);
                livroRepository.save(livro.get());
                System.out.println("Livro Devolvido com sucesso!");
            }else  {
                System.out.println("Livro Ja estava disponivel!");
            }

        } else {
            System.out.println("Livro nao encontrado.");
        }
    }

    public void listarTodosLivros(){
        livroRepository.findAll().forEach(livro -> System.out.println(livro));

    }

    public void listarLivrosDisponiveis(){
        livroRepository.findAll().forEach(livro -> { if (!livro.isEmprestado()) {
            System.out.println(livro);
        }
        });
    }




    public void listarLivrosEmprestados(){
        livroRepository.findAll().forEach(livro -> { if (livro.isEmprestado()) {
            System.out.println(livro);
        }
        });
    }


    public void adicionarLivro(int idAutor, Livro livro) {

        Optional<Autor> autor = autorRepository.findById(idAutor);

        if (autor.isPresent()) {
            Autor autorEncontrado = autor.get();
            livro.setAutor(autorEncontrado);
            livroRepository.save(livro);
            System.out.println("Livro cadastrado com sucesso!");

        } else {
            System.out.println("Autor não encontrado.");
        }
    }


}
