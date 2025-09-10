package aula_enum;

public class PrincipalNome {

	public static void main(String[] args) {
		for(NomesPessoas nome: NomesPessoas.values()) {
			System.out.println("O nome é: " + nome);
		}

	}

}
