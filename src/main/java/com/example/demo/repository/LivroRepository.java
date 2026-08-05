package com.example.demo.repository;
import com.example.demo.entities.Livro;
import org.springframework.data.jpa.repository.JpaRepository;


public interface LivroRepository extends JpaRepository<Livro, Integer>{
    boolean existsByTituloIgnoreCase(String titulo);
}
