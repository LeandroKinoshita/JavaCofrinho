package empresa;

import java.util.Scanner;

public class Menu {
	
	private Scanner scanner;
	private Cofrinho cofrinho;
	
	public Menu() {
		scanner = new Scanner(System.in);
		cofrinho = new Cofrinho();
	}
	
	public void exibirMenu() {
		System.out.println("  Menu");
		System.out.println("1-Adicionar");
		System.out.println("2-Remover");
		System.out.println("3-Listar Moedas");
		System.out.println("4-Calcular Total em R$");
		System.out.println("0-Encerrar");
		
		String opcaoSelecionada = scanner.next();
		
		switch (opcaoSelecionada) {
			case "0":
				System.out.println("Encerrando.....");
				break;
			
			case "1":
				exibirSubMenuAdd();
				exibirMenu();
				break;
				
			case"2":
				exibirSubMenuRemove();
				exibirMenu();
				break;
						
				
			case "3":
				cofrinho.listagemMoedas();
				exibirMenu();				
				break;
				
			case "4":
				double valorTotalConvertido = cofrinho.totalConvertido();
				System.out.println("Valor Total em R$" + valorTotalConvertido );
				exibirMenu();
				break;
				
			default:
				System.out.println("----------------");
				System.out.println("Opção inválida! ");
				System.out.println("                ");
				System.out.println("Digite novamente");
				System.out.println("----------------");
				exibirMenu();
				break;
		
		}
	}
	
	private void exibirSubMenuAdd() {
		System.out.println("Escolha a Moeda: ");
		System.out.println("1 - Real: ");
		System.out.println("2 - Dolar: ");
		System.out.println("3 - Euro: ");
		
		int opcaoMoeda = scanner.nextInt();
		
		System.out.println("Digite o valor: ");
		String valorMoeda = scanner.next();
		valorMoeda = valorMoeda.replace(",",".");
		double valorMoedas = Double.valueOf(valorMoeda);
		
		if (opcaoMoeda == 1) {
			Real moeda = new Real(valorMoedas);
			cofrinho.adicionar(moeda);
			
		} else if(opcaoMoeda == 2) {
			Dolar moeda = new Dolar(valorMoedas);
			cofrinho.adicionar(moeda);
			
		} else if(opcaoMoeda == 3) {
			Euro moeda = new Euro(valorMoedas);
			cofrinho.adicionar(moeda);
			
			
		} else 
			System.out.println("Numero Inválido ");
			exibirMenu();
				
			
			
		}
		
	private void exibirSubMenuRemove() {
			System.out.println("Escolha a Moeda: ");
			System.out.println("1 - Real: ");
			System.out.println("2 - Dolar: ");
			System.out.println("3 - Euro: ");
			
			int opcaoMoeda = scanner.nextInt();
			
			System.out.println("Digite o valor: ");
			String valorMoeda = scanner.next();
			valorMoeda = valorMoeda.replace(",",".");
			double valorMoedas = Double.valueOf(valorMoeda);
			
			if (opcaoMoeda == 1) {
				Real moeda = new Real(valorMoedas);
				cofrinho.remover(moeda);
				
			} else if(opcaoMoeda == 2) {
				Dolar moeda = new Dolar(valorMoedas);
				cofrinho.remover(moeda);
				
			} else if(opcaoMoeda == 3) {
				Euro moeda = new Euro(valorMoedas);
				cofrinho.remover(moeda);
				
				
			} else 
				System.out.println("Numero Inválido ");
				exibirMenu();
		
		
	}

}
