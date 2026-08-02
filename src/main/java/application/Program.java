package application;

import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao = -1;
        do {
            System.out.println("========= Biblioteca =========\n" +
                    "\n" +
                    "1 - Adicionar livro\n" +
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
                case 1:{ //

                    break;
                }

                case 2:{ //

                    break;
                }

                case 3:{ //

                    break;
                }

                case 4:{ //

                    break;
                }

                case 5:{ //

                    break;
                }

                case 6:{ //

                    break;
                }

                case 7:{ //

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
