package projeto_final_bloco_01.model;

public class Camiseta extends Produto{
	
	private String cor;
	
	public Camiseta(int id, String nome, int categoria, float preco, String cor) {
		super(id, nome, categoria, preco);
		this.cor = cor;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public void visualizar() {
		super.visualizar();
		System.out.printf("Cor escolhida: %s\n", this.cor);
	}
	
	

}
