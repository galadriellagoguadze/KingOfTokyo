package kot;

public class Monstro {
	
	private String nome;
	private int vida;
	private int sucesso;
	private int energia;
	//sem retorno
	public Monstro(String nome) {
		this.energia = 100;
		this.vida = 100;
		this.sucesso = 0;
		this.nome = nome;
	}

	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getVida() {
		return vida;
	}

	public void setVida(int vida) {
		this.vida = vida;
	}

	public int getSucesso() {
		return sucesso;
	}

	public void setSucesso(int sucesso) {
		this.sucesso = sucesso;
	}

	public int getEnergia() {
		return energia;
	}

	public void setEnergia(int energia) {
		this.energia = energia;
	}
	
	
	public String exibeMonstro() {
		return "Monstro [nome=" + nome + ", vida=" + vida + ", sucesso=" + sucesso + ", energia=" + energia + "]";
	}
}
