package poo;

public class Carrinho {
	String cor;
	String marca;
	double altura;
	double largura;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public double getLargura() {
		return largura;
	}

	public void setLargura(double largura) {
		this.largura = largura;
	}

	public String andar() {
		return "Andando";
	}

	public String armazenarComputadores() {
		return "Armazenando computadores";
	}

	public String abrirPortas() {
		return "Abrindo portas";
	}

	public String fecharPortas() {
		return "Fechando portas";
	}

}
