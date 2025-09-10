package aula_enum;

public class PrincipalCarro {

	public static void main(String[] args) {
		for(MarcaCarro carro: MarcaCarro.values()) {
			System.out.println("A marca é: " + carro);
		}

	}

}
