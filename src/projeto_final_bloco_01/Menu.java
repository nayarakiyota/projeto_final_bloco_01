package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Scanner;

import projeto_final_bloco_01.controller.ProdutoController;
import projeto_final_bloco_01.model.Calca;
import projeto_final_bloco_01.model.Camiseta;
import projeto_final_bloco_01.model.Produto;
import projeto_final_bloco_01.util.Cores;

public class Menu {

		private static final Scanner leia = new Scanner(System.in);
		private static ProdutoController produtoController = new ProdutoController();
			
		public static void main(String[] args) {
		
		
			int opcao;
						
			criarProdutosTeste();
			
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

			// Verifica qual opção do menu o usuário escolheu e executa a ação correspondente
			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_RED + "Criar Produto\n\n");

				cadastrarProduto();
				
				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_RED + "Listar todos os Produtos\n\n");

				listarProdutos();
				
				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_RED + "Consultar dados do Produto - por ID\n\n");

				procurarProdutoPorId();
				
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_RED + "Atualizar dados do Produto\n\n");

				atualizarProduto();
				
				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_RED + "Apagar o Produto\n\n");
				
				deletarProduto();
				
				keyPress();
				break;
				
			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
				keyPress();
				break;


			}
			
		}

}
						
		// Exibe informações sobre o projeto e a pessoa desenvolvedora
		public static void sobre() {
			System.out.println(Cores.TEXT_RED_BOLD_BRIGHT + Cores.ANSI_BLACK_BACKGROUND + "**********************************************");
			System.out.println("* Projeto Desenvolvido por:                   ");
			System.out.println("* Nayara Kiyota                               ");
			System.out.println("* github.com/nayarakiyota                     ");
			System.out.println("**********************************************" + Cores.TEXT_RESET);	
		
		}

		// Método responsável por aguardar o usuário pressionar a tecla Enter para continuar
		public static void keyPress() {
			System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
			leia.nextLine();
		
		}
		
		// Método responsável por criar alguns produtos de teste automaticamente ao iniciar o programa
		private static void criarProdutosTeste() {
			
			produtoController.cadastrar(new Calca(produtoController.gerarId(), "Calça Jeans", 1, 300.00f, 42));
			produtoController.cadastrar(new Camiseta(produtoController.gerarId(), "Camiseta Bandas", 2, 69.90f, "Preta"));
		}
		
		// Método responsável por listar todas as produtos
		private static void listarProdutos() {
			produtoController.listarTodas();
		}
		
		// Método responsável por criar um novo produto com os dados digitados pelo usuário
		private static void cadastrarProduto() {

			System.out.print("Digite o nome do Produto: ");
			String nome = leia.nextLine();
			
			System.out.print("Digite a Categoria da produto (1 - Calça | 2 - Camiseta): ");
			int categoria = leia.nextInt();
			leia.nextLine();

			System.out.print("Digite o Preco inicial: ");
			float preco = leia.nextFloat();
			leia.nextLine();

			switch (categoria) {
			case 1 -> {
				System.out.print("Digite o Tamanho do Produto: ");
				int tamanho = leia.nextInt();
				leia.nextLine();

				// Automatiza o id da produto através do método gerarId()
				produtoController.cadastrar(new Calca(produtoController.gerarId(), nome, categoria, preco, tamanho));
			}
			case 2 -> {
				System.out.print("Digite a cor do Produto: ");
				String cor = leia.nextLine();
				produtoController.cadastrar(new Camiseta(produtoController.gerarId(), nome, categoria, preco, cor));
			}
			default -> System.out.println(Cores.TEXT_RED + "Categoria de produto inválido!" + Cores.TEXT_RESET);
			}
		}

		// Método responsável por procurar um produto já cadastrado pelo número
		private static void procurarProdutoPorId() {

			System.out.print("Digite o número do produto: ");
			int id = leia.nextInt();
			leia.nextLine();

			produtoController.procurarPorId(id);
		}
		
		// Método responsável por excluir um produto existente pelo id
		private static void deletarProduto() {

			System.out.print("Digite o número do produto: ");
			int id = leia.nextInt();
			leia.nextLine();
		
		
		// Busca o produto pelo número
				Produto produto = produtoController.buscarNaCollection(id);

		// Verifica se a produto existe
		if (produto != null) {

			// Confirmação da exclusão
			System.out.print("\nTem certeza que deseja excluir este produto? (S/N): ");
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S")) {
				produtoController.deletar(id);
			} else {
				System.out.println("\nOperação cancelada!");
			}

			} else {
				System.out.printf("\nO produto número %d não foi encontrado!", id);
			}
		}


		//Método responsável por atualizar os dados de um produto existente pelo id
		private static void atualizarProduto() {

			System.out.print("Digite o número do produto: ");
			int id = leia.nextInt();
			leia.nextLine();

		// Busca a produto pelo número
		Produto produto = produtoController.buscarNaCollection(id);

		// Se o produto existir
		if (produto != null) {

			// Obtém os dados atuais
			String nome = produto.getNome();
			int categoria = produto.getCategoria();
			float preco = produto.getPreco();

			// Atualiza o nome do produto (ou mantém nome atual se apertar Enter)
			System.out.printf("Nome atual: %s\nDigite o novo nome do Produto (Pressione ENTER para manter o valor atual): ", nome);
			String entrada = leia.nextLine();
			nome = entrada.isEmpty() ? nome : entrada;

			// Atualiza o preco do produto (ou mantém valor atual se apertar Enter)
			System.out.printf("Preço atual: %.2f\nDigite o novo Preço (Pressione ENTER para manter o valor atual): ", preco);
			entrada = leia.nextLine();
			
			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",", "."));
	
			// Se o produto for da categoria Calça
			switch (categoria) {
			case 1 -> {

				int tamanho = ((Calca) produto).getTamanho();

				System.out.printf("Tamanho atual é: %d\nDigite o novo Tamanho (Pressione ENTER para manter o valor atual): ", tamanho);
							String entradaTamanho = leia.nextLine();
							tamanho = entradaTamanho.isEmpty() ? tamanho :Integer.parseInt(entradaTamanho);

							produtoController.atualizar(new Calca(id, nome, categoria, preco, tamanho));

						}
						
						case 2 -> {

							String cor = ((Camiseta) produto).getCor();

							System.out.printf("A Cor atual é: %s\nDigite a nova Cor (Pressione ENTER para manter o valor atual): ", cor);
							entrada = leia.nextLine();
							cor = entrada.isEmpty() ? cor : entrada;
							produtoController.atualizar(new Camiseta(id, nome, categoria, preco, cor));
						}
						// Se o categoria da produto for inválido
						default -> System.out.println(Cores.TEXT_RED + "Categoria de produto inválido!" + Cores.TEXT_RESET);
						}

					} else {
						// Caso a produto não exista
						System.out.printf("\nO produto número %d não foi encontrado!", id);
					
					}
		}
	}
				
			
		
		
		
		
		
		
		
		
		
		
		
		
