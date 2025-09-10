package aula_enum;

public class PrincipalDisciplinas {

	public static void main(String[] args) {
		for(DisciplinasEM disciplinas: DisciplinasEM.values()) {
			System.out.println("A disciplina é: " + disciplinas);
		}

	}

}
