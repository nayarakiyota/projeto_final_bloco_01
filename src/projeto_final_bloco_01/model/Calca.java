package projeto_final_bloco_01.model;

public class Calca extends Produto {
	
	private int tamanho;
	
	public Calca(int id, String nome, int categoria, float preco, int tamanho) {
		super(id, nome, categoria, preco);
		this.tamanho = tamanho;
	}

	public int getTamanho() {
		return tamanho;
	}

	public void setTamanho(int tamanho) {
		this.tamanho = tamanho;
	}

	public void visualizar() {
		super.visualizar();
		System.out.printf("Tamanho escolhido: %s\n", this.tamanho);
	}
	

}
