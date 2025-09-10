package aula_enum;

public class PrincipalMercado {

	public static void main(String[] args) {
		for(ProdutoMercado mercado: ProdutoMercado.values()) {
			System.out.println("O produto é: " + mercado);
		}

	}

}
