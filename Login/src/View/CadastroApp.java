package View;

import DAO.UsuarioDAO;
import Model.Usuario;
import java.util.Scanner;

public class CadastroApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioDAO dao = new UsuarioDAO();
        int opcao;

        do {
            System.out.println("\n== MENU ==");
            System.out.println("(1) Já tenho cadastro (Login)");
            System.out.println("(2) Cadastrar novo usuário");
            System.out.println("(0) Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n== LOGIN ==");

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    Usuario usuario = dao.autenticar(email, senha);
                    if (usuario != null) {
                        System.out.println("Login bem-sucedido. Bem-vindo(a), " + usuario.getNome() + "!");
                    } else {
                        System.out.println("Email ou senha incorretos.");
                    }
                    break;

                case 2:
                    System.out.println("\n== CADASTRO ==");

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();

                    System.out.print("Email: ");
                    email = scanner.nextLine();

                    if (dao.emailExistente(email)) {
                        System.out.println("Este email já está cadastrado. Tente outro.");
                        break;
                    }

                    System.out.print("Senha: ");
                    senha = scanner.nextLine();

                    Usuario novo = new Usuario();
                    novo.setNome(nome);
                    novo.setCpf(cpf);
                    novo.setEmail(email);
                    novo.setSenha(senha);

                    dao.inserir(novo);
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
