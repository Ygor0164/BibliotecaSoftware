package com.example.demo;

import com.example.demo.entities.Autor;
import com.example.demo.entities.Livro;
import com.example.demo.repository.AutorRepository;
import com.example.demo.service.AutorService;
import com.example.demo.service.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.repository.LivroRepository;

import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class Application implements CommandLineRunner {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private BibliotecaService bibliotecaService;

    @Autowired
    private AutorService autorService;

    @Autowired
    private AutorRepository autorRepository;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }


    @Override
    public void run(String... args) {

        Scanner input = new Scanner(System.in);
        int opcao = -1;

        do {
            System.out.println("========= Biblioteca =========\n" +
                    "\n" +
                    "1 - Cadastrar livro\n" +
                    "\n" +
                    "2 - Remover livro\n" +
                    "\n" +
                    "3 - Emprestar livro\n" +
                    "\n" +
                    "4 - Devolver livro\n" +
                    "\n" +
                    "5 - Listar todos\n" +
                    "\n" +
                    "6 - Listar disponíveis\n" +
                    "\n" +
                    "7 - Listar emprestados\n" +
                    "\n" +
                    "(8) -> Login Autor\n" +
                    "\n" +
                    "0 - Sair");
            opcao = input.nextInt();
            switch (opcao) {
                case 1:{ //Cadastrar livro
                    String nome;
                    do {
                        System.out.print("Título do livro: ");
                        nome = input.nextLine();
                        if (nome.isBlank()) {
                            System.out.println("O título do livro deve ser preenchido.");
                        }
                    } while (nome.isBlank());


                    int ano;
                    do {
                        System.out.print("Ano de publicação: ");
                        ano = input.nextInt();
                        if (ano < 1500) {
                            System.out.println("O ano deve ser maior ou igual a 1500.");
                        }
                    } while (ano < 1500);

                    int idAutor;
                        System.out.print("Id do Autor: ");
                        idAutor = input.nextInt();

                    Optional<Autor> autor = autorRepository.findById(idAutor);

                    if (autor.isPresent()) {
                        Livro livro = new Livro(nome, ano);

                        livro.setAutor(autor.get());

                        bibliotecaService.cadastrarLivro(livro);



                    }else {
                        System.out.println("Autor nao encontrado. ");
                        break;
                    }

                    break;
                }

                case 2:{ //Remover livro
                    System.out.println("Id do livro:");
                    int id = input.nextInt();

                    bibliotecaService.removerLivro(id);

                    break;
                }

                case 3:{ //Emprestar livro
                    System.out.println("id do livro:");
                    int id = input.nextInt();

                    bibliotecaService.emprestarLivro(id);

                    break;
                }

                case 4:{ //Devolver livro
                    System.out.println("id do livro:");
                    int id = input.nextInt();

                    bibliotecaService.devolverLivro(id);

                    break;
                }

                case 5:{ //Listar todos
                    bibliotecaService.listarTodosLivros();
                    break;
                }

                case 6:{ //Listar disponíveis
                    bibliotecaService.listarLivrosDisponiveis();
                    break;
                }

                case 7:{ //Listar emprestados
                    bibliotecaService.listarLivrosEmprestados();
                    break;
                }

                case 8: {
                    int opcao2 = -1;

                    do {
                        System.out.println("========= Autor =========\n" +
                                "\n" +
                                "1 - Cadastrar Autor\n" +
                                "\n" +
                                "2 - Remover Autor\n" +
                                "\n" +
                                "3 - Listar Autor\n" +
                                "\n" +
                                "(0) <- Retornar");
                        opcao2 = input.nextInt();

                        switch (opcao2) {
                            case 1:{// Cadastrar Autor
                                System.out.println("Nome do autor? ");
                                input.nextLine();

                                String nome = input.nextLine();

                                autorService.cadastrarAutor(nome);
                                break;
                            }
                            case 2:{//Remover Autor
                                System.out.println("Qual o id do autor? ");
                                int idAutor = input.nextInt();

                                autorService.removerAutor(idAutor);

                                break;
                            }
                            case 3:{//Listar Autor
                                autorService.listarAutores();
                                break;
                            }
                            case 0:{
                                System.out.println("Retornando...");
                                break;
                            }
                            default:{
                                System.out.println("Opcao invalida.");
                                break;
                            }
                        }

                    }while (opcao2 != 0);

                }

                case 0:{ // SAIR
                    System.out.println("Sistema Encerrado!");
                    break;
                }
                default:{ // OPCAO INVALIDA
                    System.out.println("Opcao Invalida!");
                    break;
                }

            }
        }while(opcao != 0);


    }
}