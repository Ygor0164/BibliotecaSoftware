package com.example.demo.service;

import com.example.demo.entities.Autor;
import com.example.demo.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AutorService {
    AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public void cadastrarAutor(String nome){
        Autor autor = new Autor(nome);
        autorRepository.save(autor);
    }

    public void removerAutor(int id){
        autorRepository.deleteById(id);
    }

    public void listarAutores(){
        autorRepository.findAll().forEach(autor -> System.out.println(autor));
    }

    public AutorRepository getAutorRepository() {
        return autorRepository;
    }
}