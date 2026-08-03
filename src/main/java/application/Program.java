package application;

import entities.Livro;
import service.BibliotecaService;

import java.lang.ref.SoftReference;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        BibliotecaService bibliotecaService = new BibliotecaService();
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





                    String autor;
                    do {
                        System.out.print("Autor: ");
                        autor = input.nextLine();
                        if (autor.isBlank()) {
                            System.out.println("O autor deve ser preenchido.");
                        }
                    } while (autor.isBlank());





                    int ano;
                    do {
                        System.out.print("Ano de publicação: ");
                        ano = input.nextInt();
                        if (ano < 1500) {
                            System.out.println("O ano deve ser maior ou igual a 1500.");
                        }
                    } while (ano < 1500);
                    input.nextLine();




                    Livro livro = new Livro(nome, autor, ano);
                    bibliotecaService.cadastrarLivro(livro);
                    break;
                }

                case 2:{ //Remover livro
                    System.out.println("Nome do livro:");
                    input.nextLine();
                    String nome = input.nextLine();

                    bibliotecaService.removerLivro(nome);

                    break;
                }

                case 3:{ //Emprestar livro
                    System.out.println("Nome do livro:");
                    input.nextLine();
                    String nome = input.nextLine();

                    bibliotecaService.emprestarLivro(nome);

                    break;
                }

                case 4:{ //Devolver livro
                    System.out.println("Nome do livro:");
                    input.nextLine();
                    String nome = input.nextLine();

                    bibliotecaService.devolverLivro(nome);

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
