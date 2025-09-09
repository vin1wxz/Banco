import java.util.Scanner; 			
import java.text.DecimalFormat; 

public class AtividadeBanco {
    public static void main(String[] args) {
        			// Inicializa o Scanner para leitura de entrada do usuário
        Scanner scanner = new Scanner(System.in);
        			// Cria um objeto DecimalFormat para formatar valores monetários (ex: R$ 123,45)
        DecimalFormat df = new DecimalFormat("R$ #,##0.00");
        			// Variável para armazenar o saldo inicial (começa em 0)
        double saldo = 0.0;
        			// Define o limite de saque diário como R$ 500,00
        double limiteSaqueDiario = 500.0;
        			// Controla o total sacado no dia
        double totalSacadoHoje = 0.0;
        			// Define a senha correta para acesso ao sistema
        String senhaCorreta = "1234";
        			// Contador de tentativas de senha
        int tentativas = 0;
        				
        boolean acessoPermitido = false;

        			// Validação da senha (máximo de 3 tentativas)
        while (tentativas < 3 && !acessoPermitido) {
            System.out.print("Digite a senha: ");
            String senha = scanner.nextLine(); 
            if (senha.equals(senhaCorreta)) {
                acessoPermitido = true; 
            } else {
                tentativas++;		//contador de tentativas
                System.out.println("Senha incorreta. Tentativas restantes: " + (3 - tentativas));
            }
        }

        // Verifica se o acesso foi negado após 3 tentativas
        if (!acessoPermitido) {
            System.out.println("Acesso bloqueado. Número máximo de tentativas excedido.");
            scanner.close(); // Fecha o Scanner
            return; // Encerra o programa
        }

        					// Laço principal do programa, mantém o menu ativo até o usuário escolher sair
        while (true) {
          
            System.out.println("\n=== Caixa Eletrônico ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinheiro");
            System.out.println("3. Sacar dinheiro");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            						// Variável para armazenar a opção escolhida
            int opcao;
            try {
            						// Tenta converter a entrada do usuário para um número inteiro
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
            						// Caso a entrada não seja um número válido, exibe mensagem de erro
                System.out.println("Opção inválida! Digite um número entre 1 e 4.");
                continue; 
            }

            					// Estrutura switch para processar a opção escolhida
            switch (opcao) {
                case 1:
                				// Consulta de saldo
                    System.out.println("Saldo atual: " + df.format(saldo));
                    break;

                case 2:
           
                											// Depósito de dinheiro
                    System.out.print("Digite o valor para depósito: R$ ");
                    try {
                    									// Tenta converter a entrada para um número decimal
                        double deposito = Double.parseDouble(scanner.nextLine());
                        									// Verifica se o valor é válido (maior que zero)
                        if (deposito <= 0) {
                            System.out.println("Erro: Valor de depósito deve ser maior que zero.");
                        } else {
                            saldo += deposito;										
                            System.out.println("Depósito de " + df.format(deposito) + " realizado com sucesso!");
                            System.out.println("Novo saldo: " + df.format(saldo));
                        }
                    } catch (NumberFormatException e) {
                    											// Caso a entrada não seja um número correto, mostra mensagem de erro
                        System.out.println("Erro: Digite um valor válido.");
                    }
                    break;

                case 3:
                									// Saque de dinheiro
                    System.out.print("Digite o valor para saque: R$ ");
                    try {
                    									// Tenta converter a entrada para um número decimal
                        double saque = Double.parseDouble(scanner.nextLine());
                        								// Verifica se o valor é válido (maior que zero)
                        if (saque <= 0) {
                            System.out.println("Erro: Valor de saque deve ser maior que zero.");
                        }
                        								// Verifica se há saldo suficiente
                        else if (saque > saldo) {
                            System.out.println("Erro: Saldo insuficiente.");
                        }
                        								// Verifica se o saque excede o limite diário
                        else if (saque + totalSacadoHoje > limiteSaqueDiario) {
                            System.out.println("Erro: Limite de saque diário (R$ 500,00) excedido.");
                        } else {
                            saldo -= saque;								 // Subtrai o valor do saldo
                            totalSacadoHoje += saque; 					// Atualiza o total sacado no dia
                            System.out.println("Saque de " + df.format(saque) + " realizado com sucesso!");
                            System.out.println("Novo saldo: " + df.format(saldo));
                        }
                    } catch (NumberFormatException e) {
                    	
                        // Caso a entrada não seja um número válido, exibe mensagem de erro
                        System.out.println("Erro: Digite um valor válido.");
                    }
                    break;

                case 4:
                    // Opção de sair do programa
                    System.out.println("Obrigado por usar o Caixa Eletrônico. Até logo!");
                    scanner.close(); 
                    return; 
                default:
                    // Caso a opção seja inválida
                    System.out.println("Opção inválida! Digite um número entre 1 e 4.");
            }
        }
    }
}