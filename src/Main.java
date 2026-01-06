import java.util.Scanner;

public class Main {

    static void mostrarInformacoes(String nome, int idade, double saldo, String senha) {
        System.out.println("---Suas informações ---");
        System.out.println("--Seu nome é : " + nome);
        System.out.println("--Seu saldo atual é : " + saldo);
        System.out.println("--Sua idade é : " + idade);
        System.out.println("--Sua senha é : " + senha);

        if (idade >= 18) {
            System.out.println("Você é maior de idade e PODE ter conta bancária");
        } else {
            System.out.println("Você é menor de idade e NÃO pode ter conta bancária");
        }
    }

    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);
        boolean sistemaRodando = true;

        // ================= REGISTRO =================
        System.out.println("---Registro---");

        System.out.println("Qual seu nome?");
        String nome = entrada.nextLine();

        System.out.println("Qual sua idade?");
        int idade = entrada.nextInt();
        entrada.nextLine();

        System.out.println("Digite sua senha:");
        String senha = entrada.nextLine();

        System.out.println("---Cadastrado com sucesso---");

        for (int i = 0; i < 40; i++) {
            System.out.println();
        }

        // ================= LOGIN =================
        while (sistemaRodando) {

            System.out.println("---Logar no sistema---");
            System.out.println("Digite o nome de usuário cadastrado:");
            String confereNome = entrada.nextLine();

            if (!nome.equals(confereNome)) {
                System.out.println("Nome não cadastrado no sistema");
                continue; // volta para o login
            }

            System.out.println("Nome cadastrado no sistema");
            System.out.println("Digite sua senha cadastrada:");
            String confereSenha = entrada.nextLine();

            if (!senha.equals(confereSenha)) {
                System.out.println("Senha não cadastrada no sistema");
                continue; // volta para o login
            }

            System.out.println("Senha correta");

            for (int i = 0; i < 40; i++) {
                System.out.println();
            }

            double valorDepositado = 0.0;
            boolean menuAtivo = true;

            System.out.println("---Login realizado com sucesso---");

            // ================= MENU =================
            while (menuAtivo) {

                mostrarInformacoes(nome, idade, valorDepositado, senha);

                System.out.println();
                System.out.println("Digite a opção desejada:");
                System.out.println("1 -- Mudar informações do usuário");
                System.out.println("2 -- Fazer depósito na conta");
                System.out.println("3 -- Sair ");

                int opcao = entrada.nextInt();
                entrada.nextLine();

                switch (opcao) {

                    case 1:
                        System.out.println("1 -- Mudar informação do usuário");
                        System.out.println("--- Selecione a informação a ser MUDADA : ---");
                        System.out.println(" 1 -- Seu nome é : " + nome);
                        System.out.println(" 2 -- Sua idade é : " + idade);
                        System.out.println(" 3 -- Sua senha é : " + senha);

                        int opcaoMudarUsuario = entrada.nextInt();
                        entrada.nextLine();

                        switch (opcaoMudarUsuario){

                            case 1:
                                System.out.println("Tem certeza que deseja mudar seu NOME?\n1-SIM\n2-NÃO ");
                                int opcaoMudarNome = entrada.nextInt();
                                entrada.nextLine();

                                if (opcaoMudarNome == 1) {
                                    System.out.println("Digite o NOVO nome:");
                                    nome = entrada.nextLine();
                                    System.out.println("Seu novo nome é " + nome);
                                }
                                break;

                            case 2:
                                System.out.println("Tem certeza que deseja mudar a sua IDADE?\n1-SIM\n2-NÃO");
                                int opcaoMudarIdade = entrada.nextInt();
                                entrada.nextLine();

                                if (opcaoMudarIdade == 1) {
                                    System.out.println("Digite sua NOVA idade:");
                                    idade = entrada.nextInt();
                                    entrada.nextLine();
                                }
                                break;

                            case 3:
                                System.out.println("Tem certeza que deseja mudar sua SENHA?\n1-SIM\n2-NÃO");
                                int opcaoMudarSenha = entrada.nextInt();
                                entrada.nextLine();

                                if (opcaoMudarSenha == 1) {
                                    System.out.println("Digite a NOVA senha:");
                                    senha = entrada.nextLine();
                                    System.out.println("Senha alterada com sucesso!");
                                }
                                break;
                        }
                        break;

                    case 2:
                        System.out.println("Digite o valor do depósito:");
                        double valorTemp = entrada.nextDouble();
                        entrada.nextLine();

                        if (valorTemp > 0) {
                            valorDepositado += valorTemp;
                            System.out.println("DEPÓSITO REALIZADO COM SUCESSO");
                        } else {
                            System.out.println("Valor inválido");
                        }
                        break;

                    case 3:
                        System.out.println("Tem certeza que quer voltar para o login?");
                        System.out.println("1 - SIM");
                        System.out.println("2 - NÃO");

                        int opcaoSair = entrada.nextInt();
                        entrada.nextLine();

                        if (opcaoSair == 1){
                            menuAtivo = false;
                            System.out.println("Voltando para o login...");
                        }
                        break;

                    default:
                        System.out.println("!! -- OPÇÃO INVÁLIDA -- !!");
                }
            }
        }
    }
}
