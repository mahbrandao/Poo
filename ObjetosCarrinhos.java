package poo;

public class ObjetosCarrinhos {

	public static void main(String[] args) {
		Carrinho carrinho1 = new Carrinho();
		Carrinho carrinho2 = new Carrinho();

		carrinho1.setCor("Cinza");
		carrinho1.setMarca("TES");
		carrinho1.setAltura(120);
		carrinho1.setLargura(70);

		carrinho2.setCor("Branco");
		carrinho2.setMarca("Power Cart");
		carrinho2.setAltura(170);
		carrinho2.setLargura(90);

		System.out.println("----- OBJETO 1 -----");
		System.out.println(carrinho1.getCor());
		System.out.println(carrinho1.getMarca());
		System.out.println(carrinho1.getAltura());
		System.out.println(carrinho1.getLargura());
		System.out.println(carrinho1.armazenarComputadores());

		System.out.println("----- OBJETO 2 -----");
		System.out.println(carrinho2.getCor());
		System.out.println(carrinho2.getMarca());
		System.out.println(carrinho2.getAltura());
		System.out.println(carrinho2.getLargura());
		System.out.println(carrinho2.fecharPortas());

	}

}
