package poo;

public class ObjetosPessoa {

	public static void main(String[] args) {
		// Criando objetos de classe Pessoa
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();

		// obj 1
		pessoa1.setNome("Tom Cruise");
		pessoa1.setIdade(60);
		pessoa1.setEndereco("Califórnia, USA");
		pessoa1.setProfissao("Ator");
		pessoa1.setCpf("30296678542");
		pessoa1.setRg("69975232");

		// obj 2
		pessoa2.setNome("Messi");
		pessoa2.setIdade(39);
		pessoa2.setEndereco("Miami, USA");
		pessoa2.setProfissao("Jogador de Futebol");
		pessoa1.setCpf("45586213255");
		pessoa1.setRg("6822763");

		// Chamando o método get() p apresentar os objts
		System.out.println("----- OBJETO 1 -----");
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getCpf());
		System.out.println(pessoa1.getRg());

		System.out.println("----- OBJETO 2 -----");
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getCpf());
		System.out.println(pessoa2.getRg());
	}

}
