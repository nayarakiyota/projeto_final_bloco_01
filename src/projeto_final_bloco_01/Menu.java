package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Scanner;

import projeto_final_bloco_01.model.Calca;
import projeto_final_bloco_01.model.Camiseta;
import projeto_final_bloco_01.util.Cores;

public class Menu {

		private static final Scanner leia = new Scanner(System.in);
			
		public static void main(String[] args) {
		
		
			int opcao;
						
			Calca c1 = new Calca(1, "Calça Jeans", 1, 300.00f, 42);
			c1.visualizar();
			
			Camiseta ca1 = new Camiseta(2, "Camiseta Bandas", 2, 69.90f, "Preta");
			ca1.visualizar();
			
			// Laço de repetição que mantém o menu rodando até a opção sair ser acionada								
			while (true) {
						
			System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + Cores.ANSI_BLACK_BACKGROUND
				    + "************************************************\n"
				    + "*                                              *\n"
				    + "*                 LOJINHA                      *\n"
				    + "*______________________________________________*\n"
				    + "*                                              *\n"
				    + "*   1 - Cadastrar Produto                      *\n"
				    + "*   2 - Listar todos os Produtos               *\n"
				    + "*   3 - Buscar Produto		               *\n"
				    + "*   4 - Atualizar Produto   		       *\n"
				    + "*   5 - Deletar Produto                        *\n"
				    + "*   0 - Sair                                   *\n"
				    + "*                                              *\n"
				    + "*______________________________________________*\n"
				    + "*  Entre com a opção desejada:                 *\n"
				    + "************************************************"
				    + Cores.ANSI_RESET);
			
			
			// Tenta capturar a opção digitada
			// Caso o usuário digite algo inválido, mostra mensagem de erro
			
			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 5");
				leia.nextLine();
			}

			// Se a opção for 0, o sistema será finalizado (System.exit(0))
			if (opcao == 0) {
				System.out.println(Cores.TEXT_RED_BOLD + "\nLOJINHA - PRA QUEM TEM ESTILO!");
				sobre();
				leia.close();
				System.exit(0);
			}

			// Verifica qual opção do menu o usuário escolheu e executa a ação
			// correspondente
			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_RED + "Criar Produto\n\n");

				
				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_RED + "Listar todos os Produtos\n\n");

				
				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_RED + "Consultar dados do Produto - por ID\n\n");

				
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_RED + "Atualizar dados do Produto\n\n");

				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_RED + "Apagar o Produto\n\n");
				
				keyPress();
				break;
			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				keyPress();
				break;


			}
			
		}

}
		
		private static void criarProdutosTeste() {
			// TODO Auto-generated method stub
			
		}

		// Exibe informações sobre o projeto e a pessoa desenvolvedora
		public static void sobre() {
			System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + Cores.ANSI_BLACK_BACKGROUND + "**********************************************");
			System.out.println("* Projeto Desenvolvido por:                   ");
			System.out.println("* Nayara Kiyota                               ");
			System.out.println("* github.com/nayarakiyota                     ");
			System.out.println("**********************************************" + Cores.TEXT_RESET);	
		
		}

		// Método responsável por aguardar o usuário pressionar a tecla Enter para
		// continuar
		public static void keyPress() {
			System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
			leia.nextLine();
		
		}
		

}
			
		
		
		
		
		
		
		
		
		
		
		
		
