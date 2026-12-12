
package PetShop;

import java.util.Scanner;

public class SistemaPetShop {

    private static Scanner entrada = new Scanner(System.in);

    private static CadastroAnimais cadastroAnimais =
            new CadastroAnimais();

    private static CadastroTutores cadastroTutores =
            new CadastroTutores();

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       SISTEMA PET SHOP");
        System.out.println("================================");

        if (!realizarLogin()) {
            System.out.println("Acesso encerrado.");
            return;
        }

        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    menuAnimais();
                    break;

                case 2:
                    menuTutores();
                    break;

                case 3:
                    exibirRelatorio();
                    break;

                case 0:
                    System.out.println("Sistema encerrado. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        entrada.close();
    }

    // LOGIN ADMINISTRATIVO
    private static boolean realizarLogin() {

        System.out.println("\n--- LOGIN ADMINISTRATIVO ---");

        System.out.print("Usuário: ");
        String usuario = entrada.nextLine();

        System.out.print("Senha: ");
        String senha = entrada.nextLine();

        if (usuario.equals("admin") &&
            senha.equals("123456")) {

            System.out.println("\nLogin realizado com sucesso!");
            return true;
        }

        System.out.println("\nUsuário ou senha incorretos!");
        return false;
    }

    // MENU PRINCIPAL
    private static void exibirMenuPrincipal() {

        System.out.println("\n================================");
        System.out.println("          MENU PRINCIPAL");
        System.out.println("================================");
        System.out.println("1 - Gerenciar animais");
        System.out.println("2 - Gerenciar tutores");
        System.out.println("3 - Relatório do sistema");
        System.out.println("0 - Sair");
        System.out.println("================================");
    }

    // MENU DE ANIMAIS
    private static void menuAnimais() {

        int opcao;

        do {
            System.out.println("\n--- GERENCIAMENTO DE ANIMAIS ---");
            System.out.println("1 - Cadastrar animal");
            System.out.println("2 - Listar animais");
            System.out.println("3 - Buscar animal");
            System.out.println("4 - Atualizar animal");
            System.out.println("5 - Excluir animal");
            System.out.println("0 - Voltar");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    cadastrarAnimal();
                    break;

                case 2:
                    cadastroAnimais.listarTodos();
                    break;

                case 3:
                    buscarAnimal();
                    break;

                case 4:
                    atualizarAnimal();
                    break;

                case 5:
                    excluirAnimal();
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // CADASTRAR ANIMAL
    private static void cadastrarAnimal() {

        System.out.println("\n--- CADASTRO DE ANIMAL ---");

        int codigo = lerInteiro("Código: ");

        if (cadastroAnimais.buscarPorCodigo(codigo) != null) {
            System.out.println("Código já cadastrado!");
            return;
        }

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Espécie: ");
        String especie = entrada.nextLine();

        System.out.print("Raça: ");
        String raca = entrada.nextLine();

        int idade = lerInteiro("Idade: ");

        if (idade < 0) {
            System.out.println("A idade não pode ser negativa!");
            return;
        }

        int codigoTutor = lerInteiro("Código do tutor: ");

        if (cadastroTutores.buscarPorCodigo(codigoTutor) == null) {
            System.out.println("Tutor não encontrado!");
            return;
        }

        Animal animal = new Animal(
                codigo, nome, especie, raca, idade, codigoTutor
        );

        if (cadastroAnimais.cadastrar(animal)) {
            System.out.println("Animal cadastrado com sucesso!");
        }
    }

    // BUSCAR ANIMAL
    private static void buscarAnimal() {

        int codigo = lerInteiro("Informe o código do animal: ");

        Animal animal = cadastroAnimais.buscarPorCodigo(codigo);

        if (animal == null) {
            System.out.println("Animal não encontrado!");
        } else {
            animal.exibirDados();
        }
    }

    // ATUALIZAR ANIMAL
    private static void atualizarAnimal() {

        int codigo = lerInteiro("Código do animal: ");

        Animal animal = cadastroAnimais.buscarPorCodigo(codigo);

        if (animal == null) {
            System.out.println("Animal não encontrado!");
            return;
        }

        System.out.print("Novo nome: ");
        String nome = entrada.nextLine();

        System.out.print("Nova espécie: ");
        String especie = entrada.nextLine();

        System.out.print("Nova raça: ");
        String raca = entrada.nextLine();

        int idade = lerInteiro("Nova idade: ");

        if (idade < 0) {
            System.out.println("A idade não pode ser negativa!");
            return;
        }

        if (cadastroAnimais.atualizar(
                codigo, nome, especie, raca, idade)) {

            System.out.println("Animal atualizado com sucesso!");
        }
    }

    // EXCLUIR ANIMAL
    private static void excluirAnimal() {

        int codigo = lerInteiro("Código do animal: ");

        if (cadastroAnimais.excluir(codigo)) {
            System.out.println("Animal excluído com sucesso!");
        } else {
            System.out.println("Animal não encontrado!");
        }
    }

    // MENU DE TUTORES
    private static void menuTutores() {

        int opcao;

        do {
            System.out.println("\n--- GERENCIAMENTO DE TUTORES ---");
            System.out.println("1 - Cadastrar tutor");
            System.out.println("2 - Listar tutores");
            System.out.println("3 - Buscar tutor");
            System.out.println("4 - Atualizar tutor");
            System.out.println("5 - Excluir tutor");
            System.out.println("0 - Voltar");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    cadastrarTutor();
                    break;

                case 2:
                    cadastroTutores.listarTodos();
                    break;

                case 3:
                    buscarTutor();
                    break;

                case 4:
                    atualizarTutor();
                    break;

                case 5:
                    excluirTutor();
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // CADASTRAR TUTOR
    private static void cadastrarTutor() {

        System.out.println("\n--- CADASTRO DE TUTOR ---");

        int codigo = lerInteiro("Código: ");

        if (cadastroTutores.buscarPorCodigo(codigo) != null) {
            System.out.println("Código já cadastrado!");
            return;
        }

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Telefone: ");
        String telefone = entrada.nextLine();

        System.out.print("E-mail: ");
        String email = entrada.nextLine();

        System.out.print("Endereço: ");
        String endereco = entrada.nextLine();

        Tutor tutor = new Tutor(
                codigo, nome, telefone, email, endereco
        );

        if (cadastroTutores.cadastrar(tutor)) {
            System.out.println("Tutor cadastrado com sucesso!");
        }
    }

    // BUSCAR TUTOR
    private static void buscarTutor() {

        int codigo = lerInteiro("Informe o código do tutor: ");

        Tutor tutor = cadastroTutores.buscarPorCodigo(codigo);

        if (tutor == null) {
            System.out.println("Tutor não encontrado!");
        } else {
            tutor.exibirDados();
        }
    }

    // ATUALIZAR TUTOR
    private static void atualizarTutor() {

        int codigo = lerInteiro("Código do tutor: ");

        Tutor tutor = cadastroTutores.buscarPorCodigo(codigo);

        if (tutor == null) {
            System.out.println("Tutor não encontrado!");
            return;
        }

        System.out.print("Novo nome: ");
        String nome = entrada.nextLine();

        System.out.print("Novo telefone: ");
        String telefone = entrada.nextLine();

        System.out.print("Novo e-mail: ");
        String email = entrada.nextLine();

        System.out.print("Novo endereço: ");
        String endereco = entrada.nextLine();

        if (cadastroTutores.atualizar(
                codigo, nome, telefone, email, endereco)) {

            System.out.println("Tutor atualizado com sucesso!");
        }
    }

    // EXCLUIR TUTOR
    private static void excluirTutor() {

        int codigo = lerInteiro("Código do tutor: ");

        if (cadastroTutores.excluir(codigo)) {
            System.out.println("Tutor excluído com sucesso!");
        } else {
            System.out.println("Tutor não encontrado!");
        }
    }

    // RELATÓRIO
    private static void exibirRelatorio() {

        System.out.println("\n================================");
        System.out.println("       RELATÓRIO DO SISTEMA");
        System.out.println("================================");

        System.out.println("Total de animais: "
                + cadastroAnimais.quantidadeAnimais());

        System.out.println("Total de tutores: "
                + cadastroTutores.quantidadeTutores());

        System.out.println("================================");
    }

    // LEITURA DE NÚMEROS
    private static int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);
            String valor = entrada.nextLine();

            try {
                return Integer.parseInt(valor);

            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido!");
            }
        }
    }
}
