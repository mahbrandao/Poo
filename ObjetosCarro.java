package poo;

public class ObjetosCarro {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		Carro carro2 = new Carro();

		carro1.setCor("Cinza");
		carro1.setPlaca("BRA2E19");
		carro1.setModelo("Onix");
		carro1.setMarca("Chevrolet");

		carro2.setCor("Branco");
		carro2.setPlaca("CLE9J67");
		carro2.setModelo("HB20");
		carro2.setMarca("Hyundai");

		System.out.println("----- OBJETO 1 -----");
		System.out.println(carro1.getCor());
		System.out.println(carro1.getPlaca());
		System.out.println(carro1.getModelo());
		System.out.println(carro1.getMarca());
		System.out.println(carro1.acelerar());

		System.out.println("----- OBJETO 2 -----");
		System.out.println(carro2.getCor());
		System.out.println(carro2.getPlaca());
		System.out.println(carro2.getModelo());
		System.out.println(carro2.getMarca());
		System.out.println(carro2.estacionar());
	}

}
