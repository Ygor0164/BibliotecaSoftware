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
                    System.out.println("Nome do livro:");
                    input.nextLine();

                    String nome = input.nextLine();

                    System.out.println("Nome do autor:");
                    String autor = input.nextLine();

                    System.out.println("Data de publicacao:");
                    int data_publicacao = input.nextInt();

                    Livro livro = new Livro(nome, autor, data_publicacao);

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
