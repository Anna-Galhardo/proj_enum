package aula_enum;

public class PrincipalRoupa {

	public static void main(String[] args) {
		for(MarcaRoupa marca: MarcaRoupa.values()) {
			System.out.println("A marca é: " + marca);
		}

	}

}
