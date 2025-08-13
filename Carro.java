package poo;

public class Carro {

	String cor;
	String placa;
	String modelo;
	String marca;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String acelerar() {
		return "Acelerando";
	}

	public String estacionar() {
		return "Estacionando";
	}

	public String acionarLimpador() {
		return "Limpador Ligado";
	}

	public int velocimetro() {
		return 125;
	}
}
